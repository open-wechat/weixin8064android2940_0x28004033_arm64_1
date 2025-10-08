package as0;

import com.tencent.mm.R;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f8890e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ os0.l f8891f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar, os0.l lVar, Continuation continuation) {
        super(3, continuation);
        this.f8890e = yVar;
        this.f8891f = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        u uVar = new u(this.f8890e, this.f8891f, (Continuation) obj3);
        uVar.f8889d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.n("MaasBaseUILogicUIC", (Throwable) this.f8889d, "maas error", new Object[0]);
        this.f8890e.C3().dismiss();
        ((MaasSdkUIC) this.f8891f).f4(R.string.m6j);
        return oh5.f0.f319900a;
    }
}
