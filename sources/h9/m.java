package h9;

import java.io.InputStream;

/* loaded from: classes8.dex */
public final class m extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final k f259984d;

    /* renamed from: e, reason: collision with root package name */
    public final n f259985e;

    /* renamed from: i, reason: collision with root package name */
    public long f259989i;

    /* renamed from: g, reason: collision with root package name */
    public boolean f259987g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f259988h = false;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f259986f = new byte[1];

    public m(k kVar, n nVar) {
        this.f259984d = kVar;
        this.f259985e = nVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f259988h) {
            return;
        }
        this.f259984d.close();
        this.f259988h = true;
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f259986f;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        j9.a.d(!this.f259988h);
        boolean z16 = this.f259987g;
        k kVar = this.f259984d;
        if (!z16) {
            kVar.b(this.f259985e);
            this.f259987g = true;
        }
        int iA = kVar.a(bArr, i16, i17);
        if (iA == -1) {
            return -1;
        }
        this.f259989i += iA;
        return iA;
    }
}
