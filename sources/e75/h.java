package e75;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.view.recyclerview.dragselect.GestureFoursquareRelativeLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import w71.m;

/* loaded from: classes7.dex */
public final class h extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureFoursquareRelativeLayout f219597d;

    public h(GestureFoursquareRelativeLayout gestureFoursquareRelativeLayout) {
        this.f219597d = gestureFoursquareRelativeLayout;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        boolean zOnContextClick = super.onContextClick(e16);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        boolean zOnDoubleTap = super.onDoubleTap(e16);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e16) {
        o.g(e16, "e");
        return super.onDoubleTapEvent(e16);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        o.g(e16, "e");
        return super.onDown(e16);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        return super.onFling(motionEvent, e26, f16, f17);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        o.g(e16, "e");
        GestureFoursquareRelativeLayout gestureFoursquareRelativeLayout = this.f219597d;
        g itemGestureListener = gestureFoursquareRelativeLayout.getItemGestureListener();
        if (itemGestureListener != null) {
            itemGestureListener.a(e16, gestureFoursquareRelativeLayout);
        }
        super.onLongPress(e16);
        ie0.a.h(this, "com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        g itemGestureListener = this.f219597d.getItemGestureListener();
        return itemGestureListener != null ? itemGestureListener.b(motionEvent, e26, f16, f17, this.f219597d) : super.onScroll(motionEvent, e26, f16, f17);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        o.g(e16, "e");
        super.onShowPress(e16);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        o.g(e16, "e");
        return super.onSingleTapConfirmed(e16);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        boolean zOnSingleTapUp = super.onSingleTapUp(e16);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/view/recyclerview/dragselect/GestureFoursquareRelativeLayout$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
