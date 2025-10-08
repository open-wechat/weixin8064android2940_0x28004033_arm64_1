package r71;

import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AppBrandVideoViewControlBar;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class e implements d4 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandVideoViewControlBar f342941d;

    public e(AppBrandVideoViewControlBar appBrandVideoViewControlBar) {
        this.f342941d = appBrandVideoViewControlBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AppBrandVideoViewControlBar appBrandVideoViewControlBar = this.f342941d;
        appBrandVideoViewControlBar.setVisibility(8);
        appBrandVideoViewControlBar.P.d();
        return false;
    }
}
