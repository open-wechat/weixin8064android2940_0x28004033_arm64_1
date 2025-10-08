package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f66238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f66239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c1 c1Var, d5 d5Var) {
        super(1);
        this.f66238d = c1Var;
        this.f66239e = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            c1 c1Var = this.f66238d;
            l5 l5Var = c1Var.f65782o;
            r rVar = l5Var != null ? l5Var.f65956b : null;
            if (rVar != null) {
                rVar.b(false);
            }
            d5 d5Var = this.f66239e;
            d5Var.f65956b.b(true);
            c1Var.f65782o = d5Var;
            ((j1.p4) c1Var.f65780m).setValue(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
