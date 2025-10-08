package h9;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes8.dex */
public final class v implements k {

    /* renamed from: a, reason: collision with root package name */
    public final m0 f260044a;

    /* renamed from: b, reason: collision with root package name */
    public RandomAccessFile f260045b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f260046c;

    /* renamed from: d, reason: collision with root package name */
    public long f260047d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f260048e;

    public v(m0 m0Var) {
        this.f260044a = m0Var;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        long j16 = this.f260047d;
        if (j16 == 0) {
            return -1;
        }
        try {
            int i18 = this.f260045b.read(bArr, i16, (int) Math.min(j16, i17));
            if (i18 > 0) {
                this.f260047d -= i18;
                m0 m0Var = this.f260044a;
                if (m0Var != null) {
                    m0Var.a(this, i18);
                }
            }
            return i18;
        } catch (IOException e16) {
            throw new u(e16);
        }
    }

    @Override // h9.k
    public long b(n nVar) throws IOException {
        try {
            Uri uri = nVar.f259990a;
            long j16 = nVar.f259993d;
            this.f260046c = uri;
            RandomAccessFile randomAccessFile = new RandomAccessFile(nVar.f259990a.getPath(), "r");
            this.f260045b = randomAccessFile;
            randomAccessFile.seek(j16);
            long length = nVar.f259994e;
            if (length == -1) {
                length = this.f260045b.length() - j16;
            }
            this.f260047d = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.f260048e = true;
            m0 m0Var = this.f260044a;
            if (m0Var != null) {
                m0Var.d(this, nVar);
            }
            return this.f260047d;
        } catch (IOException e16) {
            throw new u(e16);
        }
    }

    @Override // h9.k
    public void close() {
        m0 m0Var = this.f260044a;
        this.f260046c = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f260045b;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e16) {
                throw new u(e16);
            }
        } finally {
            this.f260045b = null;
            if (this.f260048e) {
                this.f260048e = false;
                if (m0Var != null) {
                    m0Var.b(this);
                }
            }
        }
    }

    @Override // h9.k
    public Uri getUri() {
        return this.f260046c;
    }
}
