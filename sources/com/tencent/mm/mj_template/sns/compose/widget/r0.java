package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f66098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f66099e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f66100f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(float f16, long j16, a1.f1 f1Var) {
        super(1);
        this.f66098d = f16;
        this.f66099e = j16;
        this.f66100f = f1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.f drawWithContent = (c2.f) obj;
        kotlin.jvm.internal.o.g(drawWithContent, "$this$drawWithContent");
        q2.o0 o0Var = (q2.o0) drawWithContent;
        float fQ = o0Var.Q(this.f66098d);
        a1.f1 f1Var = this.f66100f;
        j1.d5 d5VarA = j1.r4.a(new q0(f1Var, fQ));
        j1.d5 d5VarA2 = j1.r4.a(new p0(f1Var, fQ));
        o0Var.b();
        a2.q qVar = a2.r.f743a;
        long j16 = this.f66099e;
        a2.y yVar = new a2.y(j16);
        long j17 = a2.y.f776i;
        j1.w1 w1Var = (j1.w1) d5VarA;
        c2.h.f(drawWithContent, a2.q.a(qVar, ph5.c0.i(yVar, new a2.y(j17)), 0.0f, ((Number) w1Var.getValue()).floatValue(), 0, 8, null), 0L, z1.l.a(z1.k.d(o0Var.a()), ((Number) w1Var.getValue()).floatValue()), 0.0f, null, null, 0, 122, null);
        j1.w1 w1Var2 = (j1.w1) d5VarA2;
        c2.h.f(drawWithContent, a2.q.a(qVar, ph5.c0.i(new a2.y(j17), new a2.y(j16)), z1.k.b(o0Var.a()) - ((Number) w1Var2.getValue()).floatValue(), z1.k.b(o0Var.a()), 0, 8, null), z1.f.a(0.0f, z1.k.b(o0Var.a()) - ((Number) w1Var2.getValue()).floatValue()), 0L, 0.0f, null, null, 0, 124, null);
        return oh5.f0.f319900a;
    }
}
