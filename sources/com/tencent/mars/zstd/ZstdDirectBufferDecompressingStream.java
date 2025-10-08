package com.tencent.mars.zstd;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public class ZstdDirectBufferDecompressingStream implements Closeable {
    private int consumed;
    private int produced;
    private ByteBuffer source;
    private final long stream;
    private boolean finishedFrame = false;
    private boolean closed = false;
    private boolean streamEnd = false;
    private boolean initialized = false;
    private byte[] dict = null;
    private ZstdDictDecompress fastDict = null;

    public ZstdDirectBufferDecompressingStream(ByteBuffer byteBuffer) {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Source buffer should be a direct buffer");
        }
        this.source = byteBuffer;
        this.stream = createDStream();
    }

    private static native long createDStream();

    private native long decompressStream(long j16, ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19);

    private static native int freeDStream(long j16);

    private native int initDStream(long j16);

    private native int initDStreamWithDict(long j16, byte[] bArr, int i16);

    private native int initDStreamWithFastDict(long j16, ZstdDictDecompress zstdDictDecompress);

    private void initStream() throws IOException {
        int iInitDStreamWithDict;
        ZstdDictDecompress zstdDictDecompress = this.fastDict;
        if (zstdDictDecompress != null) {
            iInitDStreamWithDict = initDStreamWithFastDict(this.stream, zstdDictDecompress);
        } else {
            byte[] bArr = this.dict;
            iInitDStreamWithDict = bArr != null ? initDStreamWithDict(this.stream, bArr, bArr.length) : initDStream(this.stream);
        }
        long j16 = iInitDStreamWithDict;
        if (!Zstd.isError(j16)) {
            this.initialized = true;
        } else {
            throw new IOException("Decompression error: " + Zstd.getErrorName(j16));
        }
    }

    private static native int recommendedDOutSize();

    public static int recommendedTargetBufferSize() {
        return recommendedDOutSize();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        try {
            if (this.initialized) {
                freeDStream(this.stream);
            }
        } finally {
            this.closed = true;
            this.initialized = false;
        }
    }

    public void finalize() {
        if (!this.closed && this.initialized) {
            freeDStream(this.stream);
        }
        this.source = null;
    }

    public boolean hasRemaining() {
        return !this.streamEnd && (this.source.hasRemaining() || !this.finishedFrame);
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Target buffer should be a direct buffer");
        }
        if (this.closed) {
            throw new IOException("Stream closed");
        }
        if (this.streamEnd) {
            return 0;
        }
        if (!this.initialized) {
            initStream();
        }
        long j16 = this.stream;
        int iPosition = byteBuffer.position();
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBuffer2 = this.source;
        long jDecompressStream = decompressStream(j16, byteBuffer, iPosition, iRemaining, byteBuffer2, byteBuffer2.position(), this.source.remaining());
        if (Zstd.isError(jDecompressStream)) {
            throw new IOException(Zstd.getErrorName(jDecompressStream));
        }
        ByteBuffer byteBuffer3 = this.source;
        byteBuffer3.position(byteBuffer3.position() + this.consumed);
        byteBuffer.position(byteBuffer.position() + this.produced);
        if (!this.source.hasRemaining()) {
            ByteBuffer byteBufferRefill = refill(this.source);
            this.source = byteBufferRefill;
            if (!byteBufferRefill.isDirect()) {
                throw new IllegalArgumentException("Source buffer should be a direct buffer");
            }
        }
        boolean z16 = jDecompressStream == 0;
        this.finishedFrame = z16;
        if (z16) {
            if (this.source.hasRemaining()) {
                initStream();
            } else {
                this.streamEnd = true;
            }
        }
        return this.produced;
    }

    public ByteBuffer refill(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    public ZstdDirectBufferDecompressingStream setDict(byte[] bArr) throws IOException {
        if (this.initialized) {
            throw new IOException("Change of parameter on initialized stream");
        }
        this.dict = bArr;
        this.fastDict = null;
        return this;
    }

    public ZstdDirectBufferDecompressingStream setDict(ZstdDictDecompress zstdDictDecompress) throws IOException {
        if (!this.initialized) {
            this.fastDict = zstdDictDecompress;
            this.dict = null;
            return this;
        }
        throw new IOException("Change of parameter on initialized stream");
    }
}
