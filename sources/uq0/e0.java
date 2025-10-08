package uq0;

import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.PlaybackTimelineToolbar;

/* loaded from: classes12.dex */
public final class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PlaybackTimelineToolbar f374754d;

    public e0(PlaybackTimelineToolbar playbackTimelineToolbar) {
        this.f374754d = playbackTimelineToolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlaybackTimelineToolbar playbackTimelineToolbar = this.f374754d;
        if (playbackTimelineToolbar.G) {
            return;
        }
        playbackTimelineToolbar.f65361x.setTranslationX((-(r1.getWidth() / 2.0f)) + (playbackTimelineToolbar.f65362y.getWidth() / 2.0f) + 0.0f);
    }
}
