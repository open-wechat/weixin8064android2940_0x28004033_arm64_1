package jr0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282609d = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f282609d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = (h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((ShootComposingPluginLayout) this.f282609d.f283094d).t0(false);
        return oh5.f0.f319900a;
    }
}
