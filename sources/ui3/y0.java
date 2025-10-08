package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.MediaTabCameraKitPluginLayout;

/* loaded from: classes13.dex */
public final class y0 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f373267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaTabCameraKitPluginLayout f373268b;

    public y0(boolean z16, MediaTabCameraKitPluginLayout mediaTabCameraKitPluginLayout) {
        this.f373267a = z16;
        this.f373268b = mediaTabCameraKitPluginLayout;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        if (!bool.booleanValue() || this.f373267a) {
            return;
        }
        this.f373268b.S.f(androidx.lifecycle.m.ON_RESUME);
    }
}
