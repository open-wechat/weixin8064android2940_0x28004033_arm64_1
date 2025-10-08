package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(j1.u2 u2Var, j1.u2 u2Var2) {
        super(1);
        this.f65837d = u2Var;
        this.f65838e = u2Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w2.k1 textLayoutResult = (w2.k1) obj;
        kotlin.jvm.internal.o.g(textLayoutResult, "textLayoutResult");
        w2.g gVar = textLayoutResult.f388563b;
        if (gVar.f388513c || ((float) i3.q.b(textLayoutResult.f388564c)) < gVar.f388515e) {
            j1.u2 u2Var = this.f65837d;
            u2Var.setValue(Double.valueOf(((Number) u2Var.getValue()).doubleValue() * 0.9d));
        } else {
            this.f65838e.setValue(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
