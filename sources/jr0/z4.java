package jr0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f283086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f283086d = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z4(this.f283086d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z4 z4Var = (z4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((ShootComposingPluginLayout) this.f283086d.f283094d).s0();
        return oh5.f0.f319900a;
    }
}
