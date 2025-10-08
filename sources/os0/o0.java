package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class o0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f321979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f321980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321981f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f321982g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(l7 l7Var, MaasSdkUIC maasSdkUIC, String str, Continuation continuation) {
        super(3, continuation);
        this.f321980e = l7Var;
        this.f321981f = maasSdkUIC;
        this.f321982g = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f321982g;
        return new o0(this.f321980e, this.f321981f, str, (Continuation) obj3).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321979d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7 l7Var = this.f321980e;
            if (l7Var.i() && !l7Var.g()) {
                n0 n0Var = new n0(this.f321982g, l7Var, null);
                this.f321979d = 1;
                if (MaasSdkUIC.C3(this.f321981f, n0Var, this) == aVar) {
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
