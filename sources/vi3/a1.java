package vi3;

import android.view.View;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;

/* loaded from: classes13.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382469d;

    /* renamed from: e */
    public final /* synthetic */ int f382470e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, int i16) {
        super(0);
        this.f382469d = professionalCameraKitPluginLayout;
        this.f382470e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ProfessionalCameraKitPluginLayout.f146637p1;
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382469d;
        int i17 = professionalCameraKitPluginLayout.getEnableLandscape() ? 0 : this.f382470e;
        professionalCameraKitPluginLayout.getCameraSwitchPlugin().b(i17);
        View cameraView = professionalCameraKitPluginLayout.getCameraView();
        kotlin.jvm.internal.o.e(cameraView, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.CameraKitView");
        ((CameraKitView) cameraView).setCurrentOrientation(i17);
        return oh5.f0.f319900a;
    }
}
