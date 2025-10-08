package vz4;

import android.view.View;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class d2 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ i8 f387639a;

    public d2(e2 e2Var, i8 i8Var) {
        this.f387639a = i8Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        i8 i8Var = this.f387639a;
        if (com.tencent.mm.storage.d3.A4(i8Var.V0())) {
            return;
        }
        nf0.i.a(false, i8Var.P0(), i8Var.V0(), ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true));
    }
}
