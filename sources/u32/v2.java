package u32;

import android.content.Context;
import android.view.View;
import fk2.f3;

/* loaded from: classes2.dex */
public final class v2 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f369515a;

    /* renamed from: b */
    public final /* synthetic */ sf2.y0 f369516b;

    /* renamed from: c */
    public final /* synthetic */ boolean f369517c;

    /* renamed from: d */
    public final /* synthetic */ int f369518d;

    public v2(c75.s0 s0Var, sf2.y0 y0Var, boolean z16, int i16) {
        this.f369515a = s0Var;
        this.f369516b = y0Var;
        this.f369517c = z16;
        this.f369518d = i16;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f369516b.getItemId();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = this.f369515a.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((f3) mVarC).gf(context, this.f369516b.f355659d.field_feedId, (8 & 4) != 0 ? false : false, (8 & 8) != 0 ? false : this.f369517c, this.f369518d, (8 & 32) != 0 ? false : false);
        }
    }
}
