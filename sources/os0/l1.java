package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(3, continuation);
        this.f321953e = maasSdkUIC;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        l1 l1Var = new l1(this.f321953e, (Continuation) obj3);
        l1Var.f321952d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.n("MaasMultiTemplate.MaasSdkUIC", (Throwable) this.f321952d, "creation error", new Object[0]);
        k kVar = this.f321953e.f65679f;
        if (kVar != null) {
            kVar.f("creation error");
        }
        return oh5.f0.f319900a;
    }
}
