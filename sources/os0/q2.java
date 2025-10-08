package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f322017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f322018e = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f322018e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f322017d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MaasSdkUIC maasSdkUIC = this.f322018e;
            boolean z16 = maasSdkUIC.F;
            this.f322017d = 1;
            if (maasSdkUIC.g4(z16, z16, this) == aVar) {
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
