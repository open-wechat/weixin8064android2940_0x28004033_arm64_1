package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f373120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(CameraKitPluginLayout cameraKitPluginLayout, int i16) {
        super(0);
        this.f373119d = cameraKitPluginLayout;
        this.f373120e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        CameraKitPluginLayout cameraKitPluginLayout = this.f373119d;
        cameraKitPluginLayout.getCameraSwitchPlugin().b(cameraKitPluginLayout.getEnableLandscape() ? 0 : this.f373120e);
        return oh5.f0.f319900a;
    }
}
