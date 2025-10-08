package r71;

import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AppBrandVideoViewControlBar;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class f implements d4 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandVideoViewControlBar f342942d;

    public f(AppBrandVideoViewControlBar appBrandVideoViewControlBar) {
        this.f342942d = appBrandVideoViewControlBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = AppBrandVideoViewControlBar.f78732p1;
        return this.f342942d.l();
    }
}
