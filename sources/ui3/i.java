package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;

/* loaded from: classes13.dex */
public final class i implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f373125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373126b;

    public i(boolean z16, CameraKitPluginLayout cameraKitPluginLayout) {
        this.f373125a = z16;
        this.f373126b = cameraKitPluginLayout;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        if (!bool.booleanValue() || this.f373125a) {
            return;
        }
        int i16 = CameraKitPluginLayout.A;
        CameraKitPluginLayout cameraKitPluginLayout = this.f373126b;
        cameraKitPluginLayout.getClass();
        try {
            if (cameraKitPluginLayout.ignoreLifeCycle) {
                return;
            }
            cameraKitPluginLayout.f146573n.f(androidx.lifecycle.m.ON_RESUME);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CameraKitPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
    }
}
