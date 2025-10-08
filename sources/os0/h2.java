package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class h2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f321895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f321896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321897f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(l7 l7Var, MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(3, continuation);
        this.f321896e = l7Var;
        this.f321897f = maasSdkUIC;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return new h2(this.f321896e, this.f321897f, (Continuation) obj3).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321895d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7 l7Var = this.f321896e;
            if (l7Var.i() && !l7Var.g()) {
                com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "recreateWithTemplateID: start play", null);
                g2 g2Var = new g2(l7Var, null);
                this.f321895d = 1;
                if (MaasSdkUIC.C3(this.f321897f, g2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
