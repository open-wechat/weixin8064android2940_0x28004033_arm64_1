package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class p1 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f321995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f321997f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(MaasSdkUIC maasSdkUIC, l7 l7Var, Continuation continuation) {
        super(1, continuation);
        this.f321996e = maasSdkUIC;
        this.f321997f = l7Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new p1(this.f321996e, this.f321997f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((p1) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321995d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f321995d = 1;
            if (MaasSdkUIC.R3(this.f321996e, this.f321997f, this) == aVar) {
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
