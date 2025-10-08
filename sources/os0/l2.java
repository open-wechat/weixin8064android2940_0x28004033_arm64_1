package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f321955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321956f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(boolean z16, MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f321955e = z16;
        this.f321956f = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f321955e, this.f321956f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l7 l7Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321954d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.f321955e && (l7Var = this.f321956f.f65677d) != null) {
                this.f321954d = 1;
                obj = l7Var.q(this);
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
