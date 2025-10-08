package com.tencent.mm.sns_compose.page;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import z4.j3;
import z4.t3;

/* loaded from: classes12.dex */
public final class o1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f183071d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f183072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f183073f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, Continuation continuation) {
        super(3, continuation);
        this.f183073f = p1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        o1 o1Var = new o1(this.f183073f, (Continuation) obj3);
        o1Var.f183071d = (j3) obj;
        o1Var.f183072e = (List) obj2;
        return o1Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j3 filter = (j3) this.f183071d;
        for (u0 u0Var : (List) this.f183072e) {
            this.f183073f.getClass();
            if (!(u0Var instanceof t0)) {
                throw new oh5.j();
            }
            m1 m1Var = new m1(u0Var, null);
            kotlin.jvm.internal.o.g(filter, "$this$filter");
            filter = new j3(new t3(filter.f441591a, m1Var), filter.f441592b);
        }
        return filter;
    }
}
