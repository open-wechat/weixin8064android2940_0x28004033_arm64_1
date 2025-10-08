package r71;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AdVideoPlayerLoadingBar;

/* loaded from: classes14.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdVideoPlayerLoadingBar f342937d;

    public b(AdVideoPlayerLoadingBar adVideoPlayerLoadingBar) {
        this.f342937d = adVideoPlayerLoadingBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AdVideoPlayerLoadingBar adVideoPlayerLoadingBar = this.f342937d;
        int paddingLeft = (((FrameLayout.LayoutParams) adVideoPlayerLoadingBar.f78717g.getLayoutParams()).leftMargin - adVideoPlayerLoadingBar.f78718h.getPaddingLeft()) - (((adVideoPlayerLoadingBar.getBarPointWidth() - adVideoPlayerLoadingBar.f78718h.getPaddingLeft()) - adVideoPlayerLoadingBar.f78718h.getPaddingRight()) / 2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) adVideoPlayerLoadingBar.f78718h.getLayoutParams();
        layoutParams.leftMargin = paddingLeft;
        adVideoPlayerLoadingBar.f78718h.setLayoutParams(layoutParams);
    }
}
