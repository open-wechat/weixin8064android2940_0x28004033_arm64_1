package rq0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class cb implements uq0.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gb f347857a;

    public cb(gb gbVar) {
        this.f347857a = gbVar;
    }

    @Override // uq0.g0
    public void a(float f16) {
        gb gbVar = this.f347857a;
        js0.m7 m7Var = (js0.m7) gbVar.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.z2(m7Var, null), 3, null);
        MJTime mJTimeO3 = gb.O3(gbVar, f16);
        uq0.h0 h0Var = (uq0.h0) gbVar.R.j();
        if (h0Var != null) {
            h0Var.a(mJTimeO3);
        }
    }

    @Override // uq0.g0
    public int b() {
        return this.f347857a.G.f8197a;
    }

    @Override // uq0.g0
    public void c(float f16) {
        gb gbVar = this.f347857a;
        MJTime mJTimeO3 = gb.O3(gbVar, f16);
        if (!mJTimeO3.isNumeric() || !gbVar.G3().e4()) {
            gbVar.M = mJTimeO3;
            return;
        }
        MJTime InvalidTime = MJTime.InvalidTime;
        kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
        gbVar.M = InvalidTime;
        gbVar.G3().h4(mJTimeO3, true, 4L);
    }

    @Override // uq0.g0
    public void d() {
        this.f347857a.S = false;
    }

    @Override // uq0.g0
    public void e(float f16) {
        gb gbVar = this.f347857a;
        d05.e.launchUI$default(gbVar, null, null, new bb(gbVar, null), 3, null);
    }
}
