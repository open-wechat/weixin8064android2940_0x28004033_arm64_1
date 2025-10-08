package xm2;

import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class r8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLongVideoPlayerSeekBar f425153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f425154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f425155f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425156g;

    public r8(FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar, int i16, int i17, FinderVideoLayout finderVideoLayout) {
        this.f425153d = finderLongVideoPlayerSeekBar;
        this.f425154e = i16;
        this.f425155f = i17;
        this.f425156g = finderVideoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f425154e;
        FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar = this.f425153d;
        finderLongVideoPlayerSeekBar.setVideoTotalTime(i16);
        finderLongVideoPlayerSeekBar.a(this.f425155f);
        o9 videoView = this.f425156g.getVideoView();
        finderLongVideoPlayerSeekBar.A(videoView != null ? videoView.getCurrentPlayMs() : 0L);
    }
}
