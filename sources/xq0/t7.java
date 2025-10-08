package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426743d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(this.f426743d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t7 t7Var = (t7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426743d;
        ShootComposingPluginLayout.h0(shootComposingPluginLayout);
        shootComposingPluginLayout.getRecordPlugin().b(false);
        shootComposingPluginLayout.getRecordTimePlugin().b();
        shootComposingPluginLayout.O0();
        shootComposingPluginLayout.getRecordPlugin().reset();
        shootComposingPluginLayout.getRecordPlugin().b(true);
        return oh5.f0.f319900a;
    }
}
