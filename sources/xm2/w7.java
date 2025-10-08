package xm2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class w7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f425255e;

    public w7(FinderVideoLayout finderVideoLayout, String str) {
        this.f425254d = finderVideoLayout;
        this.f425255e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoLayout finderVideoLayout = this.f425254d;
        o9 videoView = finderVideoLayout.getVideoView();
        if (kotlin.jvm.internal.o.a(videoView != null ? Float.valueOf(videoView.getAlpha()) : null, 1.0f)) {
            com.tencent.mm.sdk.platformtools.m2.s(finderVideoLayout.getFTPPTag(), "dismissThumb return for alpha == 1.", null);
            return;
        }
        di5.p thumbShowCallback = finderVideoLayout.getThumbShowCallback();
        if (thumbShowCallback != null) {
            thumbShowCallback.invoke(Boolean.FALSE, finderVideoLayout.getPlayInfo());
        }
        o9 videoView2 = finderVideoLayout.getVideoView();
        if (videoView2 != null) {
            videoView2.setAlpha(1.0f);
        }
        finderVideoLayout.getThumbView().setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.j(finderVideoLayout.getFTPPTag(), "[dismissThumb] " + this.f425255e + ' ' + finderVideoLayout.d0(), null);
    }
}
