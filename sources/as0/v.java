package as0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f8893e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f8894f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(kotlin.jvm.internal.c0 c0Var, y yVar, Continuation continuation) {
        super(3, continuation);
        this.f8893e = c0Var;
        this.f8894f = yVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v vVar = new v(this.f8893e, this.f8894f, (Continuation) obj3);
        vVar.f8892d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f8892d;
        m2.j("MaasBaseUILogicUIC", "change on completion", null);
        this.f8893e.f292771d = th6 == null;
        this.f8894f.C3().dismiss();
        return oh5.f0.f319900a;
    }
}
