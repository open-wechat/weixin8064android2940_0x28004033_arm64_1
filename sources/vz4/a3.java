package vz4;

import android.view.View;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class a3 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ i8 f387596a;

    /* renamed from: b */
    public final /* synthetic */ boolean f387597b;

    public a3(i8 i8Var, boolean z16) {
        this.f387596a = i8Var;
        this.f387597b = z16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        if (com.tencent.mm.storage.d3.A4(this.f387596a.V0())) {
            return;
        }
        boolean z17 = this.f387597b;
        long jP0 = this.f387596a.P0();
        String strV0 = this.f387596a.V0();
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        i8 i8Var = this.f387596a;
        ((y40.b) t0Var).cb(i8Var, v55.w.f378991s, i8Var.I0(), false);
        nf0.f fVar = nf0.i.f310827g;
        if (fVar != null) {
            fg0.j jVar = (fg0.j) fVar;
            ((rd5.t0) rd5.t0.f344539d).q(new fg0.i(jVar, jP0, z17, strV0), "KaraEvent");
        }
    }
}
