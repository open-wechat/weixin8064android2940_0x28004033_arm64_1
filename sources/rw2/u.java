package rw2;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class u extends v93.b {

    /* renamed from: a */
    public final /* synthetic */ b0 f350359a;

    public u(b0 b0Var) {
        this.f350359a = b0Var;
    }

    @Override // v93.b
    public void a(v93.a aVar, int i16, int i17, int i18, byte[] bArr) {
        if (this.f350359a.f350296f == null) {
            return;
        }
        synchronized (this) {
            b0 b0Var = this.f350359a;
            if (!b0Var.f350306s && !b0Var.f350307t) {
                this.f350359a.f350296f.post(new r(this, aVar, i16, i17, i18, (byte[]) bArr.clone(), System.currentTimeMillis()));
            }
        }
    }

    @Override // v93.b
    public void b(v93.a aVar, int i16, int i17, int i18, float[] fArr) {
        if (this.f350359a.f350296f == null) {
            return;
        }
        synchronized (this) {
            b0 b0Var = this.f350359a;
            if (!b0Var.f350306s && !b0Var.f350307t) {
                this.f350359a.f350296f.post(new s(this, aVar, i16, i17, i18, (float[]) fArr.clone()));
            }
        }
    }

    @Override // v93.b
    public void c(v93.a aVar) {
        q3 q3Var = this.f350359a.f350296f;
        if (q3Var == null) {
            return;
        }
        q3Var.post(new q(this, aVar));
    }

    @Override // v93.b
    public void d(v93.a aVar) {
        q3 q3Var = this.f350359a.f350296f;
        if (q3Var == null) {
            return;
        }
        q3Var.post(new t(this, aVar));
    }
}
