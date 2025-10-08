package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321963e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f321963e = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f321963e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321962d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.l lVar = this.f321963e.A;
            if (lVar != null) {
                this.f321962d = 1;
                if (lVar.invoke(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f321963e.A = null;
        return oh5.f0.f319900a;
    }
}
