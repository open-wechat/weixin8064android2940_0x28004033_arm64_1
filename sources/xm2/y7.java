package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import wq4.q04;

/* loaded from: classes2.dex */
public final class y7 implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLongVideoPlayerSeekBar f425303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425304e;

    public y7(FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar, FinderVideoLayout finderVideoLayout) {
        this.f425303d = finderLongVideoPlayerSeekBar;
        this.f425304e = finderVideoLayout;
    }

    @Override // oq3.e
    public void a(int i16) {
        FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar = this.f425303d;
        x3 x3Var = finderLongVideoPlayerSeekBar.playStatusListener;
        if (x3Var != null) {
            x3Var.a(i16);
        }
        FinderVideoLayout finderVideoLayout = this.f425304e;
        o9 videoView = finderVideoLayout.getVideoView();
        if (videoView != null) {
            videoView.w(i16, true, finderVideoLayout.getDefaultSeekMode());
        }
        h9.d(this.f425304e, 0, null, null, 7, null);
        finderLongVideoPlayerSeekBar.setIsPlay(true);
        di5.a onSeekEnd = finderLongVideoPlayerSeekBar.getOnSeekEnd();
        if (onSeekEnd != null) {
            onSeekEnd.invoke();
        }
        e32.e1 bulletLifecycle = finderVideoLayout.getBulletLifecycle();
        if (bulletLifecycle != null) {
            bulletLifecycle.a(i16);
        }
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            if (!playInfo.f425067g) {
                playInfo = null;
            }
            if (playInfo != null) {
                g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
                FeedData feedData = playInfo.f425061a;
                if (videoPlayBehavior != null) {
                    long expectId = feedData.getExpectId();
                    q04 q04Var = playInfo.f425063c.f319079e;
                    o9 videoView2 = finderVideoLayout.getVideoView();
                    ((g42.h) videoPlayBehavior).b(expectId, q04Var, videoView2 != null ? videoView2.getCurrentPlaySecond() : 0, i16, playInfo.f425063c);
                }
                long expectId2 = feedData.getExpectId();
                o9 videoView3 = finderVideoLayout.getVideoView();
                String videoMediaId = videoView3 != null ? videoView3.getVideoMediaId() : null;
                o9 videoView4 = finderVideoLayout.getVideoView();
                finderVideoLayout.T(expectId2, videoMediaId, videoView4 != null ? videoView4.getCurrentPlaySecond() : 0, i16);
            }
        }
    }

    @Override // oq3.e
    public void b() {
        this.f425304e.b0(false);
        FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar = this.f425303d;
        finderLongVideoPlayerSeekBar.setIsPlay(false);
        di5.a onSeekStart = finderLongVideoPlayerSeekBar.getOnSeekStart();
        if (onSeekStart != null) {
            onSeekStart.invoke();
        }
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
