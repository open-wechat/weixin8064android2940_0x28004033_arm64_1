package jr0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ir0.i f282854e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(z7 z7Var, ir0.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f282853d = z7Var;
        this.f282854e = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q5(this.f282853d, this.f282854e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q5 q5Var = (q5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z7 z7Var = this.f282853d;
        ir0.i iVar = this.f282854e;
        if (!z7Var.A1) {
            z7Var.A1 = true;
            ((ShootComposingPluginLayout) z7Var.f283094d).G0(iVar);
        }
        return oh5.f0.f319900a;
    }
}
