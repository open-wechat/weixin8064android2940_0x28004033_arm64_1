package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import nt0.kc;

/* loaded from: classes2.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f96447d;

    /* renamed from: e, reason: collision with root package name */
    public int f96448e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f96449f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderActivityTabUIC f96450g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(FinderActivityTabUIC finderActivityTabUIC, Continuation continuation) {
        super(2, continuation);
        this.f96450g = finderActivityTabUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p1 p1Var = new p1(this.f96450g, continuation);
        p1Var.f96449f = obj;
        return p1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long jC;
        Object objK;
        kotlin.jvm.internal.c0 c0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f96448e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f96449f;
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            m2.j("FinderActivityTabUIC", "CgiFutureTask", null);
            jC = kc.c();
            FinderActivityTabUIC finderActivityTabUIC = this.f96450g;
            o1 o1Var = new o1(finderActivityTabUIC);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            y12.e eVar = new y12.e(o1Var, (q2) f7257e.get(p2.f293217d), finderActivityTabUIC.getActivity(), null, 8, null);
            this.f96449f = c0Var2;
            this.f96447d = jC;
            this.f96448e = 1;
            objK = iq1.l.k(eVar, true, this);
            if (objK == aVar) {
                return aVar;
            }
            c0Var = c0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j16 = this.f96447d;
            c0Var = (kotlin.jvm.internal.c0) this.f96449f;
            ResultKt.throwOnFailure(obj);
            jC = j16;
            objK = obj;
        }
        m2.j("FinderActivityTabUIC", "CgiFutureTask:" + (kc.c() - jC), null);
        FinderActivityTabUIC finderActivityTabUIC2 = this.f96450g;
        d05.e.launchUI$default(finderActivityTabUIC2, null, null, new n1((com.tencent.mm.modelbase.f) objK, finderActivityTabUIC2, c0Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
