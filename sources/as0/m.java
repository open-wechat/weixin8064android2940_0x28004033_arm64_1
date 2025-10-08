package as0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes6.dex */
public final class m extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f8873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(y yVar, Continuation continuation) {
        super(3, continuation);
        this.f8873e = yVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        m mVar = new m(this.f8873e, (Continuation) obj3);
        mVar.f8872d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.n("MaasBaseUILogicUIC", (Throwable) this.f8872d, "maas error", new Object[0]);
        y yVar = this.f8873e;
        yVar.C3().dismiss();
        u7.g(yVar.getContext(), yVar.getString(R.string.gvm));
        yVar.F3(4);
        yVar.getContext().setResult(0);
        yVar.getContext().finish();
        return oh5.f0.f319900a;
    }
}
