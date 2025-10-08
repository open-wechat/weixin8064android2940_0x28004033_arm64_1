package ui3;

import android.view.View;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import ki3.a4;

/* loaded from: classes13.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373121d;

    /* renamed from: e */
    public final /* synthetic */ int f373122e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, int i16) {
        super(0);
        this.f373121d = improveCameraKitPluginLayout;
        this.f373122e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f373121d.getEnableLandscape() ? 0 : this.f373122e;
        float f16 = i16;
        this.f373121d.getCameraSwitchPlugin().b(f16);
        a4 switchFlashPlugin = this.f373121d.getSwitchFlashPlugin();
        if (!(switchFlashPlugin.f289945g == f16) && com.tencent.mm.app.x.INSTANCE.f51246n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordSwitchFlashPlugin", "updateOrientation " + f16 + "  " + switchFlashPlugin.f289942d.getRotation(), null);
            switchFlashPlugin.f289945g = f16;
            switchFlashPlugin.f289942d.animate().cancel();
            switchFlashPlugin.f289942d.animate().rotation(f16).setDuration(100L).start();
        }
        View cameraView = this.f373121d.getCameraView();
        kotlin.jvm.internal.o.e(cameraView, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.CameraKitView");
        ((CameraKitView) cameraView).setCurrentOrientation(i16);
        return oh5.f0.f319900a;
    }
}
