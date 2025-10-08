package oq3;

import com.tencent.mm.plugin.sight.decode.ui.SnsAdNativeLandingPagesVideoPlayerLoadingBar;

/* loaded from: classes14.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f321440d;

    /* renamed from: e */
    public final /* synthetic */ SnsAdNativeLandingPagesVideoPlayerLoadingBar f321441e;

    public p(SnsAdNativeLandingPagesVideoPlayerLoadingBar snsAdNativeLandingPagesVideoPlayerLoadingBar, int i16) {
        this.f321441e = snsAdNativeLandingPagesVideoPlayerLoadingBar;
        this.f321440d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f321441e.setVideoTotalTime(this.f321440d);
    }
}
