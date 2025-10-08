package uq0;

import android.view.MotionEvent;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.PlaybackTimelineToolbar;
import tw4.w5;

/* loaded from: classes12.dex */
public final class f0 extends w5 {

    /* renamed from: d */
    public final /* synthetic */ PlaybackTimelineToolbar f374756d;

    public f0(PlaybackTimelineToolbar playbackTimelineToolbar) {
        this.f374756d = playbackTimelineToolbar;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return true;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        this.f374756d.K.d();
        return true;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        PlaybackTimelineToolbar playbackTimelineToolbar = this.f374756d;
        float f18 = playbackTimelineToolbar.E;
        if (!playbackTimelineToolbar.F) {
            return true;
        }
        float f19 = f18 - f16;
        if (f19 < 0.0f) {
            f19 = 0.0f;
        }
        float max = playbackTimelineToolbar.A.getMax();
        if (f19 > max) {
            f19 = max;
        }
        playbackTimelineToolbar.E = f19;
        playbackTimelineToolbar.E(playbackTimelineToolbar.E);
        playbackTimelineToolbar.K.c(playbackTimelineToolbar.getPercent());
        return true;
    }
}
