package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f66152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f66153e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s2 f66154f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1.d5 f66155g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(androidx.paging.compose.e eVar, float f16, s2 s2Var, j1.d5 d5Var) {
        super(1);
        this.f66152d = eVar;
        this.f66153e = f16;
        this.f66154f = s2Var;
        this.f66155g = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyColumn = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyColumn, "$this$LazyColumn");
        androidx.paging.compose.e eVar = this.f66152d;
        if (eVar.d().f441395a instanceof z4.w0) {
            a1.r0.a(LazyColumn, null, null, d0.f65810a, 3, null);
        } else if (eVar.d().f441395a instanceof z4.v0) {
            a1.r0.a(LazyColumn, null, null, d0.f65811b, 3, null);
        } else if ((eVar.d().f441395a instanceof z4.w0) || (eVar.d().f441397c instanceof z4.w0) || eVar.c() != 0) {
            androidx.paging.compose.j.b(LazyColumn, eVar, q1.f66088d, q1.i.c(1508269015, true, new t1(this.f66153e, this.f66154f, this.f66155g)));
        } else {
            a1.r0.a(LazyColumn, null, null, d0.f65812c, 3, null);
        }
        if (eVar.d().f441397c instanceof z4.w0) {
            a1.r0.a(LazyColumn, null, null, d0.f65813d, 3, null);
        }
        return oh5.f0.f319900a;
    }
}
