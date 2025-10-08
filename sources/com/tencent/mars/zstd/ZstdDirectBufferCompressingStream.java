package com.tencent.mars.zstd;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public class ZstdDirectBufferCompressingStream implements Closeable, Flushable {
    private int level;
    private final long stream;
    private ByteBuffer target;
    private int consumed = 0;
    private int produced = 0;
    private boolean closed = false;
    private boolean initialized = false;
    private byte[] dict = null;
    private ZstdDictCompress fastDict = null;

    public ZstdDirectBufferCompressingStream(ByteBuffer byteBuffer, int i16) {
        this.target = byteBuffer;
        this.level = i16;
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Target buffer should be a direct buffer");
        }
        this.stream = createCStream();
    }

    private native int compressDirectByteBuffer(long j16, ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19);

    private static native long createCStream();

    private native int endStream(long j16, ByteBuffer byteBuffer, int i16, int i17);

    private native int flushStream(long j16, ByteBuffer byteBuffer, int i16, int i17);

    private static native int freeCStream(long j16);

    private native int initCStream(long j16, int i16);

    private native int initCStreamWithDict(long j16, byte[] bArr, int i16, int i17);

    private native int initCStreamWithFastDict(long j16, ZstdDictCompress zstdDictCompress);

    private static native long recommendedCOutSize();

    public static int recommendedOutputBufferSize() {
        return (int) recommendedCOutSize();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int iEndStream;
        if (this.closed) {
            return;
        }
        try {
            if (this.initialized) {
                do {
                    long j16 = this.stream;
                    ByteBuffer byteBuffer = this.target;
                    iEndStream = endStream(j16, byteBuffer, byteBuffer.position(), this.target.remaining());
                    long j17 = iEndStream;
                    if (Zstd.isError(j17)) {
                        throw new IOException("Compression error: " + Zstd.getErrorName(j17));
                    }
                    ByteBuffer byteBuffer2 = this.target;
                    byteBuffer2.position(byteBuffer2.position() + this.produced);
                    ByteBuffer byteBufferFlushBuffer = flushBuffer(this.target);
                    this.target = byteBufferFlushBuffer;
                    if (!byteBufferFlushBuffer.isDirect()) {
                        throw new IllegalArgumentException("Target buffer should be a direct buffer");
                    }
                    if (iEndStream > 0 && !this.target.hasRemaining()) {
                        throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                    }
                } while (iEndStream > 0);
            }
        } finally {
            freeCStream(this.stream);
            this.closed = true;
            this.initialized = false;
            this.target = null;
        }
    }

    public void compress(ByteBuffer byteBuffer) throws IOException {
        int iInitCStreamWithDict;
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Source buffer should be a direct buffer");
        }
        if (this.closed) {
            throw new IOException("Stream closed");
        }
        if (!this.initialized) {
            ZstdDictCompress zstdDictCompress = this.fastDict;
            if (zstdDictCompress != null) {
                iInitCStreamWithDict = initCStreamWithFastDict(this.stream, zstdDictCompress);
            } else {
                byte[] bArr = this.dict;
                iInitCStreamWithDict = bArr != null ? initCStreamWithDict(this.stream, bArr, bArr.length, this.level) : initCStream(this.stream, this.level);
            }
            long j16 = iInitCStreamWithDict;
            if (Zstd.isError(j16)) {
                throw new IOException("Compression error: cannot create header: " + Zstd.getErrorName(j16));
            }
            this.initialized = true;
        }
        while (byteBuffer.hasRemaining()) {
            if (!this.target.hasRemaining()) {
                ByteBuffer byteBufferFlushBuffer = flushBuffer(this.target);
                this.target = byteBufferFlushBuffer;
                if (!byteBufferFlushBuffer.isDirect()) {
                    throw new IllegalArgumentException("Target buffer should be a direct buffer");
                }
                if (!this.target.hasRemaining()) {
                    throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
                }
            }
            long j17 = this.stream;
            ByteBuffer byteBuffer2 = this.target;
            long jCompressDirectByteBuffer = compressDirectByteBuffer(j17, byteBuffer2, byteBuffer2.position(), this.target.remaining(), byteBuffer, byteBuffer.position(), byteBuffer.remaining());
            if (Zstd.isError(jCompressDirectByteBuffer)) {
                throw new IOException("Compression error: " + Zstd.getErrorName(jCompressDirectByteBuffer));
            }
            ByteBuffer byteBuffer3 = this.target;
            byteBuffer3.position(byteBuffer3.position() + this.produced);
            byteBuffer.position(byteBuffer.position() + this.consumed);
        }
    }

    public void finalize() {
        close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        int iFlushStream;
        if (this.closed || !this.initialized) {
            return;
        }
        do {
            long j16 = this.stream;
            ByteBuffer byteBuffer = this.target;
            iFlushStream = flushStream(j16, byteBuffer, byteBuffer.position(), this.target.remaining());
            long j17 = iFlushStream;
            if (Zstd.isError(j17)) {
                throw new IOException("Compression error: " + Zstd.getErrorName(j17));
            }
            ByteBuffer byteBuffer2 = this.target;
            byteBuffer2.position(byteBuffer2.position() + this.produced);
            ByteBuffer byteBufferFlushBuffer = flushBuffer(this.target);
            this.target = byteBufferFlushBuffer;
            if (!byteBufferFlushBuffer.isDirect()) {
                throw new IllegalArgumentException("Target buffer should be a direct buffer");
            }
            if (iFlushStream > 0 && !this.target.hasRemaining()) {
                throw new IOException("The target buffer has no more space, even after flushing, and there are still bytes to compress");
            }
        } while (iFlushStream > 0);
    }

    public ByteBuffer flushBuffer(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    public ZstdDirectBufferCompressingStream setDict(byte[] bArr) throws IOException {
        if (this.initialized) {
            throw new IOException("Change of parameter on initialized stream");
        }
        this.dict = bArr;
        this.fastDict = null;
        return this;
    }

    public ZstdDirectBufferCompressingStream setDict(ZstdDictCompress zstdDictCompress) throws IOException {
        if (!this.initialized) {
            this.dict = null;
            this.fastDict = zstdDictCompress;
            return this;
        }
        throw new IOException("Change of parameter on initialized stream");
    }
}
