package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ShootComposingPluginLayout f426868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426868d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z6(this.f426868d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z6 z6Var = (z6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426868d;
        boolean z16 = shootComposingPluginLayout.getRecordPlugin().f426373g.f65426q;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingPluginLayout", "CameraStatus trigger CameraGrab ,isRecording:" + z16, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "CameraGrab and StopRecord", null);
            shootComposingPluginLayout.getRecordPlugin().getClass();
        }
        return oh5.f0.f319900a;
    }
}
