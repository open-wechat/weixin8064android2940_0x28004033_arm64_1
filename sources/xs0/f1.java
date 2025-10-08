package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f427361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ls0.b0 f427362f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(b2 b2Var, ls0.b0 b0Var, Continuation continuation) {
        super(3, continuation);
        this.f427361e = b2Var;
        this.f427362f = b0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        f1 f1Var = new f1(this.f427361e, this.f427362f, (Continuation) obj3);
        f1Var.f427360d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        f1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f427360d;
        int i16 = th6 == null ? 3 : 4;
        b2 b2Var = this.f427361e;
        b2Var.o4(i16);
        b2Var.e4(th6);
        if (th6 == null) {
            b2Var.k4(this.f427362f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "export successful", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Template.TemplateControlUIC", th6, "maas error", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
