package xm2;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424826d;

    public b2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f424826d = finderFullSeekBarLayout;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f424826d;
        finderFullSeekBarLayout.v("onStopTrackingTouch");
        finderFullSeekBarLayout.setPendingExitMode(false);
        finderFullSeekBarLayout.L();
    }
}
