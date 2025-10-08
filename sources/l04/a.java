package l04;

import com.tencent.mm.R;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsFixedResolutionCameraKitPluginLayout f295067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SnsFixedResolutionCameraKitPluginLayout snsFixedResolutionCameraKitPluginLayout) {
        super(0);
        this.f295067d = snsFixedResolutionCameraKitPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$cameraView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$cameraView$2");
        CameraKitView cameraKitView = (CameraKitView) this.f295067d.findViewById(R.id.b5a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$cameraView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout$cameraView$2");
        return cameraKitView;
    }
}
