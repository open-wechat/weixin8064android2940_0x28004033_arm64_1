package os0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321907e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f321907e = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f321907e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321906d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MaasSdkUIC maasSdkUIC = this.f321907e;
            l7 l7Var = maasSdkUIC.f65677d;
            if (l7Var != null) {
                MJTime mJTime = maasSdkUIC.f65694x;
                kotlin.jvm.internal.o.f(mJTime, "access$getCurPlayTime$p(...)");
                this.f321906d = 1;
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
