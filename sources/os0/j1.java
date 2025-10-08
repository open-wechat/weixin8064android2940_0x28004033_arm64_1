package os0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class j1 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f321922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321923e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(1, continuation);
        this.f321923e = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new j1(this.f321923e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((j1) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321922d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "onResume: delay execute", null);
            MaasSdkUIC maasSdkUIC = this.f321923e;
            l7 l7Var = maasSdkUIC.f65677d;
            if (l7Var != null) {
                MJTime mJTime = maasSdkUIC.f65694x;
                kotlin.jvm.internal.o.f(mJTime, "access$getCurPlayTime$p(...)");
                this.f321922d = 1;
                obj = l7.p(l7Var, mJTime, null, this, 2, null);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return oh5.f0.f319900a;
    }
}
