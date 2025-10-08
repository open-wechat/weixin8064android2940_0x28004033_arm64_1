package com.tencent.mars.zstd;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes14.dex */
public class ZstdOutputStream extends FilterOutputStream {
    private static final int dstSize = (int) recommendedCOutSize();
    private boolean closeFrameOnFlush;
    private byte[] dict;
    private byte[] dst;
    private long dstPos;
    private ZstdDictCompress fastDict;
    private boolean frameClosed;
    private boolean isClosed;
    private int level;
    private long srcPos;
    private long stream;
    private boolean useChecksum;

    public ZstdOutputStream(OutputStream outputStream, int i16, boolean z16, boolean z17) {
        super(outputStream);
        this.srcPos = 0L;
        this.dstPos = 0L;
        this.dst = null;
        this.isClosed = false;
        this.frameClosed = true;
        this.dict = null;
        this.fastDict = null;
        this.closeFrameOnFlush = z16;
        this.level = i16;
        this.useChecksum = z17;
        this.stream = createCStream();
        this.dst = new byte[dstSize];
    }

    private native int compressStream(long j16, byte[] bArr, int i16, byte[] bArr2, int i17);

    private static native long createCStream();

    private native int endStream(long j16, byte[] bArr, int i16);

    private native int flushStream(long j16, byte[] bArr, int i16);

    private static native int freeCStream(long j16);

    private native int initCStream(long j16, int i16, int i17);

    private native int initCStreamWithDict(long j16, byte[] bArr, int i16, int i17, int i18);

    private native int initCStreamWithFastDict(long j16, ZstdDictCompress zstdDictCompress, int i16);

    private static native long recommendedCOutSize();

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        if (!this.frameClosed) {
            long jEndStream = endStream(this.stream, this.dst, dstSize);
            if (Zstd.isError(jEndStream)) {
                throw new IOException("Compression error: " + Zstd.getErrorName(jEndStream));
            }
            ((FilterOutputStream) this).out.write(this.dst, 0, (int) this.dstPos);
        }
        freeCStream(this.stream);
        ((FilterOutputStream) this).out.close();
        this.isClosed = true;
    }

    public void finalize() throws IOException {
        close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (this.frameClosed) {
            return;
        }
        if (this.closeFrameOnFlush) {
            long jEndStream = endStream(this.stream, this.dst, dstSize);
            if (Zstd.isError(jEndStream)) {
                throw new IOException("Compression error: " + Zstd.getErrorName(jEndStream));
            }
            this.frameClosed = true;
        } else {
            long jFlushStream = flushStream(this.stream, this.dst, dstSize);
            if (Zstd.isError(jFlushStream)) {
                throw new IOException("Compression error: " + Zstd.getErrorName(jFlushStream));
            }
        }
        ((FilterOutputStream) this).out.write(this.dst, 0, (int) this.dstPos);
        ((FilterOutputStream) this).out.flush();
    }

    public ZstdOutputStream setChecksum(boolean z16) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        this.useChecksum = z16;
        return this;
    }

    public ZstdOutputStream setDict(byte[] bArr) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        this.fastDict = null;
        this.dict = bArr;
        return this;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        int iInitCStreamWithDict;
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (this.frameClosed) {
            ZstdDictCompress zstdDictCompress = this.fastDict;
            if (zstdDictCompress != null) {
                iInitCStreamWithDict = initCStreamWithFastDict(this.stream, zstdDictCompress, this.useChecksum ? 1 : 0);
            } else {
                byte[] bArr2 = this.dict;
                iInitCStreamWithDict = bArr2 != null ? initCStreamWithDict(this.stream, bArr2, bArr2.length, this.level, this.useChecksum ? 1 : 0) : initCStream(this.stream, this.level, this.useChecksum ? 1 : 0);
            }
            long j16 = iInitCStreamWithDict;
            if (Zstd.isError(j16)) {
                throw new IOException("Compression error: cannot create header: " + Zstd.getErrorName(j16));
            }
            this.frameClosed = false;
        }
        int i18 = i17 + i16;
        this.srcPos = i16;
        while (this.srcPos < i18) {
            long jCompressStream = compressStream(this.stream, this.dst, dstSize, bArr, i18);
            if (Zstd.isError(jCompressStream)) {
                throw new IOException("Compression error: " + Zstd.getErrorName(jCompressStream));
            }
            long j17 = this.dstPos;
            if (j17 > 0) {
                ((FilterOutputStream) this).out.write(this.dst, 0, (int) j17);
            }
        }
    }

    public ZstdOutputStream setDict(ZstdDictCompress zstdDictCompress) throws IOException {
        if (this.frameClosed) {
            this.dict = null;
            this.fastDict = zstdDictCompress;
            return this;
        }
        throw new IOException("Change of parameter on initialized stream");
    }

    public ZstdOutputStream(OutputStream outputStream, int i16, boolean z16) {
        this(outputStream, i16, z16, false);
    }

    public ZstdOutputStream(OutputStream outputStream, int i16) {
        this(outputStream, i16, false);
    }

    public ZstdOutputStream(OutputStream outputStream) {
        this(outputStream, 3, false);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i16) throws IOException {
        write(new byte[]{(byte) i16}, 0, 1);
    }
}
