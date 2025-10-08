package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426625d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426625d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7(this.f426625d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p7 p7Var = (p7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = ShootComposingPluginLayout.T1;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426625d;
        shootComposingPluginLayout.O0();
        shootComposingPluginLayout.getRecordPlugin().b(true);
        shootComposingPluginLayout.getRecordPlugin().reset();
        return oh5.f0.f319900a;
    }
}
