package os0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f321994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(String str, Continuation continuation) {
        super(3, continuation);
        this.f321994e = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        p0 p0Var = new p0(this.f321994e, (Continuation) obj3);
        p0Var.f321993d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "buildTemplate: " + this.f321994e + " catch " + ((Throwable) this.f321993d), null);
        return oh5.f0.f319900a;
    }
}
