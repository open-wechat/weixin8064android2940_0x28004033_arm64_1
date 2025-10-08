package u70;

import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkDebugModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d1 extends vh5.l implements di5.p {
    public d1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d1 d1Var = new d1((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z2 z2Var = z2.f370708a;
        if (v55.c1.f378898a.g(new RepairerConfigRecommendRemarkDebugModel()) == 1 && (!wk5.n0.K(z2.f370712e))) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
            r1Var.n("\u4e0d\u518d\u663e\u793a");
            r1Var.g(z2.f370712e);
            r1Var.a(true);
            r1Var.b(v2.f370667a);
            r1Var.o();
        }
        return oh5.f0.f319900a;
    }
}
