package u32;

import android.content.Context;
import android.view.View;
import fk2.f3;

/* loaded from: classes2.dex */
public final class t extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f369484a;

    /* renamed from: b */
    public final /* synthetic */ sf2.y0 f369485b;

    public t(c75.s0 s0Var, sf2.y0 y0Var) {
        this.f369484a = s0Var;
        this.f369485b = y0Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f369485b.getItemId();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = this.f369484a.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((f3) mVarC).gf(context, this.f369485b.f355659d.field_feedId, (8 & 4) != 0 ? false : false, (8 & 8) != 0 ? false : true, 1, (8 & 32) != 0 ? false : false);
        }
    }
}
