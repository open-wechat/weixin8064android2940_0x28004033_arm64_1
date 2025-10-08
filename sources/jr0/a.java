package jr0;

import com.tencent.maas.camerafun.MJAIGCParams;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f282415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJAIGCParams f282416f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f282417g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(z7 z7Var, m mVar, MJAIGCParams mJAIGCParams, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f282414d = z7Var;
        this.f282415e = mVar;
        this.f282416f = mJAIGCParams;
        this.f282417g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f282414d, this.f282415e, this.f282416f, this.f282417g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "updateAIGCResult, state: " + this.f282414d.f283111s + ", isImportPreviewState: " + this.f282414d.S(), null);
        v vVar = this.f282414d.f283111s;
        v vVar2 = v.f282954s;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (vVar != vVar2 && !this.f282414d.S()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "updateAIGCResult >> Invalid state: " + this.f282414d.f283111s, null);
            return f0Var;
        }
        m mVar = this.f282415e;
        z7 this_run = this.f282414d;
        kotlin.jvm.internal.o.f(this_run, "$this_run");
        MJAIGCParams mJAIGCParams = this.f282416f;
        boolean z16 = this.f282417g;
        mVar.getClass();
        zj0.p0 p0Var = this_run.H;
        if (p0Var != null) {
            p0Var.c0(mJAIGCParams, new l(z16, this_run));
        }
        return f0Var;
    }
}
