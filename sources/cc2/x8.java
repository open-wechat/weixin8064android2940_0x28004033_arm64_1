package cc2;

import android.content.Context;

/* loaded from: classes.dex */
public final class x8 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f22787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y8 f22788b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p8 f22789c;

    public x8(kotlin.jvm.internal.c0 c0Var, y8 y8Var, p8 p8Var) {
        this.f22787a = c0Var;
        this.f22788b = y8Var;
        this.f22789c = p8Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        e8 e8Var;
        d7 d7Var;
        uc2.r rVar;
        boolean z16 = this.f22787a.f292771d;
        y8 y8Var = this.f22788b;
        if (z16 && y8Var.f22803i && (e8Var = this.f22789c.f22525f) != null && (d7Var = e8Var.f22200a) != null && (rVar = (uc2.r) ((m8) d7Var).f22446a.E3(uc2.r.class)) != null) {
            if (rVar.f372112q == null) {
                Context context = rVar.f3734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                rVar.f372112q = new wc2.n(context, rVar);
            }
            wc2.n nVar = rVar.f372112q;
            if (nVar != null) {
                nVar.u();
            }
        }
        y8Var.d();
    }
}
