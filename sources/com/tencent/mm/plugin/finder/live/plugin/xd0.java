package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class xd0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ be0 f108993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f108994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd0(be0 be0Var, boolean z16) {
        super(0);
        this.f108993d = be0Var;
        this.f108994e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        be0 be0Var = this.f108993d;
        be0Var.E.e();
        be0Var.F.c(false);
        be0Var.D.f112791a.setTranslationY(com.tencent.mm.ui.nk.b(r1.getContext()).y);
        be0Var.f106087s.setTranslationY(com.tencent.mm.ui.nk.b(be0Var.f3734d.getContext()).y);
        if (this.f108994e) {
            ah0.v.V(new ae0(be0Var));
        } else {
            be0Var.K0(8);
            di5.a aVar = be0Var.I;
            if (aVar != null) {
                aVar.invoke();
            }
            be0Var.I = null;
        }
        return oh5.f0.f319900a;
    }
}
