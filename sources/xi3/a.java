package xi3;

import com.tencent.mm.sdk.platformtools.m2;
import pm0.c;
import rm0.e;

/* loaded from: classes13.dex */
public final class a extends c {

    /* renamed from: t, reason: collision with root package name */
    public final String f424023t;

    public a() {
        super(0, 0, 0, 0, 1, 1, 15, null);
        this.f424023t = "MicroMsg.RecorderTextureRenderer";
    }

    @Override // pm0.c
    public rm0.a f() {
        return new e(this.f328709a, this.f328710b, this.f328711c, this.f328712d, this.f328713e, this.f328714f);
    }

    @Override // pm0.c
    public void m(boolean z16) {
    }

    @Override // pm0.c
    public void r(int i16) {
    }

    @Override // pm0.c
    public void t(int i16, int i17) {
        super.t(i16, i17);
    }

    @Override // pm0.c
    public void u(int i16, int i17) {
        m2.j(this.f424023t, "updateTextureSize " + i16 + ", " + i17 + "; " + this.f328709a + ", " + this.f328710b, null);
    }

    public final void v(int i16, int i17) {
        super.u(i16, i17);
    }
}
