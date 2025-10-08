package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class x1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f322085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f322087f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(MaasSdkUIC maasSdkUIC, l7 l7Var, Continuation continuation) {
        super(3, continuation);
        this.f322086e = maasSdkUIC;
        this.f322087f = l7Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return new x1(this.f322086e, this.f322087f, (Continuation) obj3).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f322085d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w1 w1Var = new w1(this.f322087f, null);
            this.f322085d = 1;
            if (MaasSdkUIC.C3(this.f322086e, w1Var, this) == aVar) {
                return aVar;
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
