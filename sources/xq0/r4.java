package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426682d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f426682d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r4 r4Var = (r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426682d;
        ShootComposingPluginLayout.h0(shootComposingPluginLayout);
        shootComposingPluginLayout.O0();
        shootComposingPluginLayout.getRecordPlugin().b(true);
        shootComposingPluginLayout.getRecordPlugin().reset();
        shootComposingPluginLayout.getFavoritePlugin().c();
        shootComposingPluginLayout.getMaterialImportUIPlugin().setVisibility(0);
        return oh5.f0.f319900a;
    }
}
