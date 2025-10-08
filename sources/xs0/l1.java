package xs0;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes6.dex */
public final class l1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f427410e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(b2 b2Var, Continuation continuation) {
        super(3, continuation);
        this.f427410e = b2Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        l1 l1Var = new l1(this.f427410e, (Continuation) obj3);
        l1Var.f427409d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Template.TemplateControlUIC", (Throwable) this.f427409d, "maas error", new Object[0]);
        b2 b2Var = this.f427410e;
        b2Var.T3().dismiss();
        u7.g(b2Var.getContext(), b2Var.getString(R.string.aq5));
        return oh5.f0.f319900a;
    }
}
