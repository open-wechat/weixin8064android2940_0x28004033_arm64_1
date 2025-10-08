package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f66193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f66194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f66195f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(float f16, s2 s2Var, androidx.paging.compose.e eVar) {
        super(2);
        this.f66193d = f16;
        this.f66194e = s2Var;
        this.f66195f = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o2.j2 SubcomposeLayout = (o2.j2) obj;
        long j16 = ((i3.c) obj2).f266494a;
        kotlin.jvm.internal.o.g(SubcomposeLayout, "$this$SubcomposeLayout");
        o2.q0 q0Var = (o2.q0) ph5.n0.X(((o2.k0) SubcomposeLayout).b(0, q1.i.c(-1740260358, true, new v1(this.f66194e, this.f66195f, (i3.c.h(j16) / this.f66193d) - (2 * 8)))));
        return o2.u0.b(SubcomposeLayout, i3.c.h(j16), i3.c.g(j16), null, new p1(q0Var != null ? q0Var.p(j16) : null), 4, null);
    }
}
