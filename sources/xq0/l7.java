package xq0;

import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f426522e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(ShootComposingPluginLayout shootComposingPluginLayout, int i16, Continuation continuation) {
        super(2, continuation);
        this.f426521d = shootComposingPluginLayout;
        this.f426522e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l7(this.f426521d, this.f426522e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l7 l7Var = (l7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426521d;
        String strG = shootComposingPluginLayout.f65472v.G();
        int i16 = 0;
        if (!(!(strG == null || wk5.n0.K(strG))) && !shootComposingPluginLayout.K) {
            i16 = this.f426522e;
        }
        float f16 = i16;
        shootComposingPluginLayout.getCameraSwitchPlugin().a(f16);
        shootComposingPluginLayout.getGenderSwitchPlugin().a(f16);
        shootComposingPluginLayout.getFlashControlPlugin().a(f16);
        shootComposingPluginLayout.getClosePlugin().a(f16);
        shootComposingPluginLayout.getReplayPlugin().a(f16);
        shootComposingPluginLayout.getBeautifyPlugin().a(f16);
        shootComposingPluginLayout.getSubtitlePlugin().a(f16);
        shootComposingPluginLayout.getCountdownPlugin().a(f16);
        shootComposingPluginLayout.getMaxRecordDurationPlugin().a(f16);
        shootComposingPluginLayout.getBackgroundPlugin().a(f16);
        CameraKitView cameraKitView = shootComposingPluginLayout.N;
        if (cameraKitView != null) {
            cameraKitView.setCurrentOrientation(i16);
        }
        return oh5.f0.f319900a;
    }
}
