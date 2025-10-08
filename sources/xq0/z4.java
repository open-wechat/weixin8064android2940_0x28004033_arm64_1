package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426866d = shootComposingPluginLayout;
        this.f426867e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z4(this.f426866d, this.f426867e, continuation);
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
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426866d;
        jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
        kotlinx.coroutines.x0 x0Var = z7Var.f283093J;
        boolean z16 = this.f426867e;
        kotlinx.coroutines.l.d(x0Var, null, null, new jr0.v3(z7Var, z16, null), 3, null);
        shootComposingPluginLayout.getCameraSwitchPlugin().b(z16);
        shootComposingPluginLayout.getFlashControlPlugin().c(shootComposingPluginLayout.getFlashControlPlugin().f264497m);
        return oh5.f0.f319900a;
    }
}
