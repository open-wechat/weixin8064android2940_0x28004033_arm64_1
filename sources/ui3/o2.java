package ui3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebviewScreenShotPluginLayout f373168d;

    public o2(WebviewScreenShotPluginLayout webviewScreenShotPluginLayout) {
        this.f373168d = webviewScreenShotPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebviewScreenShotPluginLayout webviewScreenShotPluginLayout = this.f373168d;
        RecordConfigProvider configProvider = webviewScreenShotPluginLayout.getConfigProvider();
        w6.h(configProvider != null ? configProvider.D : null);
        w6.h((String) ((oh5.n) webviewScreenShotPluginLayout.getEditPhotoWrapper().f289956h).getValue());
    }
}
