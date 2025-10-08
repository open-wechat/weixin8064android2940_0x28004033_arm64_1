package xm2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class m8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425072d;

    public m8(FinderVideoLayout finderVideoLayout) {
        this.f425072d = finderVideoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoLayout finderVideoLayout = this.f425072d;
        o9 videoView = finderVideoLayout.getVideoView();
        if ((videoView != null ? videoView.getAlpha() : 0.0f) == 0.0f) {
            return;
        }
        di5.p thumbShowCallback = finderVideoLayout.getThumbShowCallback();
        if (thumbShowCallback != null) {
            thumbShowCallback.invoke(Boolean.TRUE, finderVideoLayout.getPlayInfo());
        }
        o9 videoView2 = finderVideoLayout.getVideoView();
        if (videoView2 != null) {
            videoView2.setAlpha(0.0f);
        }
        finderVideoLayout.getThumbView().setVisibility(0);
        com.tencent.mm.sdk.platformtools.m2.j(finderVideoLayout.getFTPPTag(), "[showThumb] " + finderVideoLayout.d0(), null);
    }
}
