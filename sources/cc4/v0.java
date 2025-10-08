package cc4;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a3;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v0 extends a3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TrackCropView f22908d;

    public v0(TrackCropView trackCropView) {
        this.f22908d = trackCropView;
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView rv5, MotionEvent e16) {
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(e16, "e");
        int action = e16.getAction();
        TrackCropView trackCropView = this.f22908d;
        if (action == 0) {
            t0 callback = trackCropView.getCallback();
            if (callback == null) {
                return false;
            }
            callback.pause();
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        RecyclerView recyclerView = trackCropView.f165998e;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        if (recyclerView.getScrollState() != 0) {
            trackCropView.getClass();
            return false;
        }
        TrackCropView.a(trackCropView);
        m2.j(trackCropView.f165997d, "onInterceptTouchEvent crop: " + trackCropView.f166006p + ", " + trackCropView.f166007q, null);
        t0 callback2 = trackCropView.getCallback();
        if (callback2 != null) {
            callback2.b(trackCropView.f166006p, trackCropView.f166007q);
        }
        trackCropView.getClass();
        return false;
    }
}
