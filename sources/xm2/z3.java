package xm2;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z3 implements GestureDetector.OnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLongVideoPlayerSeekBar f425316d;

    public z3(FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar) {
        this.f425316d = finderLongVideoPlayerSeekBar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent p16, float f16, float f17) {
        kotlin.jvm.internal.o.g(p16, "p1");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent p06) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar$setVideoLongPressStateChangeListener$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar = this.f425316d;
        finderLongVideoPlayerSeekBar.N = true;
        di5.l lVar = finderLongVideoPlayerSeekBar.L;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar$setVideoLongPressStateChangeListener$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent p16, float f16, float f17) {
        kotlin.jvm.internal.o.g(p16, "p1");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent p06) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p06);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar$setVideoLongPressStateChangeListener$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(p06, "p0");
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar$setVideoLongPressStateChangeListener$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
