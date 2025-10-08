package os0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f322028d;

    public s0(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        s0 s0Var = new s0((Continuation) obj3);
        s0Var.f322028d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.n("MaasMultiTemplate.MaasSdkUIC", (Throwable) this.f322028d, "buildTemplateWithNonBlocking maas error", new Object[0]);
        return oh5.f0.f319900a;
    }
}
