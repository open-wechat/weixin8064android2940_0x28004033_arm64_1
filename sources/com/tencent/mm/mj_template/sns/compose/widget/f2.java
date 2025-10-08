package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s2 f65846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65847e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(s2 s2Var, j1.u2 u2Var) {
        super(1);
        this.f65846d = s2Var;
        this.f65847e = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j1.u2 u2Var = this.f65847e;
        u2Var.setValue(it);
        if (((Boolean) ((oh5.n) this.f65846d.f66121i).getValue()).booleanValue()) {
            s2.b(this.f65846d, (String) u2Var.getValue(), 0L, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
