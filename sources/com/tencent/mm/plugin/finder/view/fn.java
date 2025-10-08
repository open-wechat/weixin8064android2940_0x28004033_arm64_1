package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class fn implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f124209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalLongVideoPlayerSeekBar f124210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f124211f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f124212g;

    public fn(FinderThumbPlayerProxy finderThumbPlayerProxy, FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar, HorizontalVideoPreviewLayout horizontalVideoPreviewLayout, FinderVideoLayout finderVideoLayout) {
        this.f124209d = finderThumbPlayerProxy;
        this.f124210e = finderHorizontalLongVideoPlayerSeekBar;
        this.f124211f = horizontalVideoPreviewLayout;
        this.f124212g = finderVideoLayout;
    }

    @Override // oq3.e
    public void a(int i16) {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f124209d;
        int currentPlaySecond = finderThumbPlayerProxy.getCurrentPlaySecond();
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar = this.f124210e;
        xm2.x3 x3Var = finderHorizontalLongVideoPlayerSeekBar.playStatusListener;
        if (x3Var != null) {
            x3Var.a(i16);
        }
        finderThumbPlayerProxy.setVideoViewFocused(true);
        HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f124211f;
        xm2.n9 fullSeekBar = horizontalVideoPreviewLayout.getFullSeekBar();
        if (fullSeekBar != null) {
            fullSeekBar.v("HorizontalSeek");
        }
        finderThumbPlayerProxy.w(i16, true, 3);
        finderThumbPlayerProxy.play();
        horizontalVideoPreviewLayout.n(true, 1);
        di5.a onSeekEnd = finderHorizontalLongVideoPlayerSeekBar.getOnSeekEnd();
        if (onSeekEnd != null) {
            onSeekEnd.invoke();
        }
        FinderVideoLayout finderVideoLayout = this.f124212g;
        xm2.m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            if (!playInfo.f425067g) {
                playInfo = null;
            }
            xm2.m7 m7Var = playInfo;
            if (m7Var != null) {
                HorizontalVideoPreviewLayout horizontalVideoPreviewLayout2 = this.f124211f;
                g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
                FeedData feedData = m7Var.f425061a;
                if (videoPlayBehavior != null) {
                    long expectId = feedData.getExpectId();
                    oe2.p4 p4Var = m7Var.f425063c;
                    ((g42.h) videoPlayBehavior).b(expectId, p4Var.f319079e, currentPlaySecond, i16, p4Var);
                }
                finderVideoLayout.T(feedData.getExpectId(), finderThumbPlayerProxy.getVideoMediaId(), currentPlaySecond, i16);
                HorizontalVideoPreviewLayout.d(horizontalVideoPreviewLayout2, m7Var, currentPlaySecond, i16, finderThumbPlayerProxy.getVideoDurationMs(), false);
            }
        }
    }

    @Override // oq3.e
    public void b() {
        xm2.m7 playInfo = this.f124212g.getPlayInfo();
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f124209d;
        if (playInfo != null) {
            playInfo.f425071k = !finderThumbPlayerProxy.isPlaying();
        }
        finderThumbPlayerProxy.pause();
        this.f124211f.n(false, 2);
        di5.a onSeekStart = this.f124210e.getOnSeekStart();
        if (onSeekStart != null) {
            onSeekStart.invoke();
        }
    }

    @Override // oq3.e
    public void d(int i16) {
        this.f124211f.m(this.f124209d, i16);
    }
}
