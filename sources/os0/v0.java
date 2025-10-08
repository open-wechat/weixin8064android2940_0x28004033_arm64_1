package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v0 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f322061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322062e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f322063f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(MaasSdkUIC maasSdkUIC, String str, Continuation continuation) {
        super(1, continuation);
        this.f322062e = maasSdkUIC;
        this.f322063f = str;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new v0(this.f322062e, this.f322063f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((v0) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f322061d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e0 e0Var = this.f322062e.D;
            String str = this.f322063f;
            this.f322061d = 1;
            obj = g.a(e0Var, str, null, this, 2, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
