package oq3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdVideoPlayerLoadingBar f321420d;

    public b(AdVideoPlayerLoadingBar adVideoPlayerLoadingBar) {
        this.f321420d = adVideoPlayerLoadingBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AdVideoPlayerLoadingBar adVideoPlayerLoadingBar = this.f321420d;
        int paddingLeft = (((FrameLayout.LayoutParams) adVideoPlayerLoadingBar.f152722g.getLayoutParams()).leftMargin - adVideoPlayerLoadingBar.f152723h.getPaddingLeft()) - (((adVideoPlayerLoadingBar.getBarPointWidth() - adVideoPlayerLoadingBar.f152723h.getPaddingLeft()) - adVideoPlayerLoadingBar.f152723h.getPaddingRight()) / 2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) adVideoPlayerLoadingBar.f152723h.getLayoutParams();
        layoutParams.leftMargin = paddingLeft;
        adVideoPlayerLoadingBar.f152723h.setLayoutParams(layoutParams);
    }
}
