package vz4;

import android.view.View;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class b2 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ i8 f387608a;

    public b2(c2 c2Var, i8 i8Var) {
        this.f387608a = i8Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        i8 i8Var = this.f387608a;
        if (com.tencent.mm.storage.d3.A4(i8Var.V0())) {
            return;
        }
        nf0.i.a(true, i8Var.P0(), i8Var.V0(), i8Var.I0());
    }
}
