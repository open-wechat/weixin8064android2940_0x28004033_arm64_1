package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f322026d;

    /* renamed from: e */
    public final /* synthetic */ MaasSdkUIC f322027e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f322027e = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f322027e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f322026d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7 l7Var = this.f322027e.f65677d;
            if (l7Var != null) {
                this.f322026d = 1;
                obj = l7.p(l7Var, null, null, this, 3, null);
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
