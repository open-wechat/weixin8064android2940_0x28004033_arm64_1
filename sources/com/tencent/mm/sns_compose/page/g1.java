package com.tencent.mm.sns_compose.page;

import j1.u2;

/* loaded from: classes12.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f182986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f182987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f182988f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f182989g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p1 f182990h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f182991i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(androidx.paging.compose.e eVar, u2 u2Var, String str, kotlinx.coroutines.x0 x0Var, p1 p1Var, a1.f1 f1Var) {
        super(1);
        this.f182986d = eVar;
        this.f182987e = u2Var;
        this.f182988f = str;
        this.f182989g = x0Var;
        this.f182990h = p1Var;
        this.f182991i = f1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyColumn = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyColumn, "$this$LazyColumn");
        String str = this.f182988f;
        u2 u2Var = this.f182987e;
        a1.r0.a(LazyColumn, null, null, q1.i.c(-822235289, true, new c1(str, u2Var)), 3, null);
        androidx.paging.compose.e eVar = this.f182986d;
        if (eVar.d().f441395a instanceof z4.w0) {
            a1.r0.a(LazyColumn, null, null, g.f182981a, 3, null);
        } else {
            u2Var.setValue("");
            androidx.paging.compose.j.b(LazyColumn, eVar, d1.f182968d, q1.i.c(422118722, true, new f1(this.f182989g, this.f182990h, this.f182991i, eVar)));
            if (eVar.d().f441397c instanceof z4.w0) {
                a1.r0.a(LazyColumn, null, null, g.f182982b, 3, null);
            }
            a1.r0.a(LazyColumn, null, null, g.f182983c, 3, null);
        }
        return oh5.f0.f319900a;
    }
}
