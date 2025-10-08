package com.tencent.qqmusic.mediaplayer.seektable;

import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public class ParsableInputStreamWrapper implements Closeable, Parsable {
    private final IDataSource dataSource;
    private final byte[] intBuffer = new byte[4];
    private final byte[] longBuffer = new byte[8];
    private long position = 0;

    public ParsableInputStreamWrapper(IDataSource iDataSource) {
        this.dataSource = iDataSource;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public long available() {
        return this.dataSource.getSize() - this.position;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dataSource.close();
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public void readBytes(byte[] bArr, int i16, int i17) {
        this.position = this.position + this.dataSource.readAt(r6, bArr, i16, i17);
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public int readInt() {
        IDataSource iDataSource = this.dataSource;
        long j16 = this.position;
        byte[] bArr = this.intBuffer;
        int at5 = iDataSource.readAt(j16, bArr, 0, bArr.length);
        this.position += at5;
        byte[] bArr2 = this.intBuffer;
        if (at5 != bArr2.length) {
            return -1;
        }
        return ((bArr2[0] & 255) << 24) | ((bArr2[1] & 255) << 16) | ((bArr2[2] & 255) << 8) | (bArr2[3] & 255);
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public int[] readIntArray(int i16) {
        int[] iArr = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            iArr[i17] = readInt();
        }
        return iArr;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public void readIntArrayInterleaved(int i16, int[]... iArr) {
        for (int i17 = 0; i17 < i16; i17++) {
            for (int[] iArr2 : iArr) {
                iArr2[i17] = readInt();
            }
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public long readLong() {
        IDataSource iDataSource = this.dataSource;
        long j16 = this.position;
        byte[] bArr = this.longBuffer;
        int at5 = iDataSource.readAt(j16, bArr, 0, bArr.length);
        this.position += at5;
        if (at5 != this.longBuffer.length) {
            return -1L;
        }
        return (r1[7] & 255) | ((r1[0] & 255) << 56) | ((r1[1] & 255) << 48) | ((r1[2] & 255) << 40) | ((r1[3] & 255) << 32) | ((r1[4] & 255) << 24) | ((r1[5] & 255) << 16) | ((r1[6] & 255) << 8);
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public long[] readLongArray(int i16) {
        long[] jArr = new long[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            jArr[i17] = readLong();
        }
        return jArr;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public void readLongArrayInterleaved(int i16, long[]... jArr) {
        for (int i17 = 0; i17 < i16; i17++) {
            for (long[] jArr2 : jArr) {
                jArr2[i17] = readLong();
            }
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public String readString(int i16) {
        byte[] bArr = new byte[i16];
        readBytes(bArr, 0, i16);
        return new String(bArr, Charset.defaultCharset());
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public long skip(long j16) {
        long jAvailable = available();
        if (jAvailable > j16) {
            this.position += j16;
            return j16;
        }
        this.position += jAvailable;
        return jAvailable;
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.Parsable
    public long tell() {
        return this.position;
    }
}
