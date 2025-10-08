package cf5;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class g extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f23518d;

    /* renamed from: e, reason: collision with root package name */
    public long f23519e;

    /* renamed from: f, reason: collision with root package name */
    public long f23520f;

    public g(RandomAccessFile randomAccessFile, long j16) throws IOException {
        long length = randomAccessFile.length();
        this.f23518d = randomAccessFile;
        this.f23520f = j16;
        this.f23519e = length;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f23520f < this.f23519e ? 1 : 0;
    }

    @Override // java.io.InputStream
    public int read() {
        int i16 = e.f23506a;
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) != -1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        long j17 = this.f23519e;
        long j18 = this.f23520f;
        if (j16 > j17 - j18) {
            j16 = j17 - j18;
        }
        this.f23520f = j18 + j16;
        return j16;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        synchronized (this.f23518d) {
            long j16 = this.f23519e;
            long j17 = this.f23520f;
            long j18 = j16 - j17;
            if (i17 > j18) {
                i17 = (int) j18;
            }
            this.f23518d.seek(j17);
            int i18 = this.f23518d.read(bArr, i16, i17);
            if (i18 <= 0) {
                return -1;
            }
            this.f23520f += i18;
            return i18;
        }
    }
}
