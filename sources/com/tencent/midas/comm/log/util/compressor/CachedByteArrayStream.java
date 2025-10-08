package com.tencent.midas.comm.log.util.compressor;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public class CachedByteArrayStream extends OutputStream {
    private final int BUFFER_SIZE;
    private final byte[] _bytes;
    protected byte[] buf;
    protected int count;

    public CachedByteArrayStream() {
        this.BUFFER_SIZE = 512;
        byte[] bArr = new byte[512];
        this._bytes = bArr;
        this.buf = bArr;
    }

    private static void checkOffsetAndCount(int i16, int i17, int i18) {
        if ((i17 | i18) < 0 || i17 > i16 || i16 - i17 < i18) {
            throw new ArrayIndexOutOfBoundsException("arrayLength: " + i16 + ", offset: " + i17 + ", count: " + i18);
        }
    }

    private void expand(int i16) {
        int i17 = this.count;
        int i18 = i17 + i16;
        byte[] bArr = this.buf;
        if (i18 <= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[(i16 + i17) * 2];
        System.arraycopy(bArr, 0, bArr2, 0, i17);
        this.buf = bArr2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
    }

    public synchronized void reset() {
        this.buf = this._bytes;
        this.count = 0;
    }

    public int size() {
        return this.count;
    }

    public synchronized byte[] toByteArray() {
        byte[] bArr;
        int i16 = this.count;
        bArr = new byte[i16];
        System.arraycopy(this.buf, 0, bArr, 0, i16);
        return bArr;
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i16, int i17) {
        checkOffsetAndCount(bArr.length, i16, i17);
        if (i17 == 0) {
            return;
        }
        expand(i17);
        System.arraycopy(bArr, i16, this.buf, this.count, i17);
        this.count += i17;
    }

    public synchronized void writeTo(OutputStream outputStream) {
        outputStream.write(this.buf, 0, this.count);
    }

    @Deprecated
    public String toString(int i16) {
        int size = size();
        char[] cArr = new char[size];
        for (int i17 = 0; i17 < size; i17++) {
            cArr[i17] = (char) (((i16 & 255) << 8) | (this.buf[i17] & 255));
        }
        return new String(cArr);
    }

    public CachedByteArrayStream(int i16) {
        this.BUFFER_SIZE = 512;
        this._bytes = new byte[512];
        if (i16 >= 0) {
            this.buf = new byte[i16];
            return;
        }
        throw new IllegalArgumentException("size < 0");
    }

    public String toString(String str) {
        return new String(this.buf, 0, this.count, str);
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i16) {
        if (this.count == this.buf.length) {
            expand(1);
        }
        byte[] bArr = this.buf;
        int i17 = this.count;
        this.count = i17 + 1;
        bArr[i17] = (byte) i16;
    }
}
