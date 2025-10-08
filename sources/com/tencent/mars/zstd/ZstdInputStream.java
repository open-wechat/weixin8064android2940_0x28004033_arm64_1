package com.tencent.mars.zstd;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes14.dex */
public class ZstdInputStream extends FilterInputStream {
    private static final int srcBuffSize = (int) recommendedDInSize();
    private byte[] dict;
    private long dstPos;
    private ZstdDictDecompress fastDict;
    private boolean frameFinished;
    private boolean isClosed;
    private boolean isContinuous;
    private byte[] src;
    private long srcPos;
    private long srcSize;
    private long stream;

    public ZstdInputStream(InputStream inputStream) {
        super(inputStream);
        this.dstPos = 0L;
        this.srcPos = 0L;
        this.srcSize = 0L;
        this.src = null;
        this.isContinuous = false;
        this.frameFinished = true;
        this.isClosed = false;
        this.dict = null;
        this.fastDict = null;
        this.src = new byte[srcBuffSize];
        this.stream = createDStream();
    }

    private static native long createDStream();

    private native int decompressStream(long j16, byte[] bArr, int i16, byte[] bArr2, int i17);

    private static native int freeDStream(long j16);

    private native int initDStream(long j16);

    private native int initDStreamWithDict(long j16, byte[] bArr, int i16);

    private native int initDStreamWithFastDict(long j16, ZstdDictDecompress zstdDictDecompress);

    private static native long recommendedDInSize();

    private static native long recommendedDOutSize();

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        long j16 = this.srcSize;
        long j17 = this.srcPos;
        return j16 - j17 > 0 ? (int) (j16 - j17) : ((FilterInputStream) this).in.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        freeDStream(this.stream);
        ((FilterInputStream) this).in.close();
        this.isClosed = true;
    }

    public void finalize() throws IOException {
        close();
    }

    public boolean getContinuous() {
        return this.isContinuous;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ae A[SYNTHETIC] */
    @Override // java.io.FilterInputStream, java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(byte[] r12, int r13, int r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mars.zstd.ZstdInputStream.read(byte[], int, int):int");
    }

    public ZstdInputStream setContinuous(boolean z16) {
        this.isContinuous = z16;
        return this;
    }

    public ZstdInputStream setDict(byte[] bArr) throws IOException {
        if (!this.frameFinished) {
            throw new IOException("Change of parameter on initialized stream");
        }
        this.dict = bArr;
        this.fastDict = null;
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j16) throws IOException {
        int i16;
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (j16 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(recommendedDOutSize(), j16);
        byte[] bArr = new byte[iMin];
        long j17 = j16;
        while (j17 > 0 && (i16 = read(bArr, 0, (int) Math.min(iMin, j17))) >= 0) {
            j17 -= i16;
        }
        return j16 - j17;
    }

    public ZstdInputStream setDict(ZstdDictDecompress zstdDictDecompress) throws IOException {
        if (this.frameFinished) {
            this.fastDict = zstdDictDecompress;
            this.dict = null;
            return this;
        }
        throw new IOException("Change of parameter on initialized stream");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int i16 = read(bArr, 0, 1);
        return i16 > 0 ? bArr[0] & 255 : i16;
    }
}
