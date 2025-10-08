package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f427322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f427323f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f427324g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(kotlin.jvm.internal.c0 c0Var, b2 b2Var, String str, Continuation continuation) {
        super(3, continuation);
        this.f427322e = c0Var;
        this.f427323f = b2Var;
        this.f427324g = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f427324g;
        c1 c1Var = new c1(this.f427322e, this.f427323f, str, (Continuation) obj3);
        c1Var.f427321d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f427321d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "change on completion", null);
        this.f427322e.f292771d = th6 == null;
        b2 b2Var = this.f427323f;
        b2Var.n4();
        b2Var.T3().dismiss();
        b2Var.m4();
        b2Var.h4(th6, this.f427324g);
        return oh5.f0.f319900a;
    }
}
