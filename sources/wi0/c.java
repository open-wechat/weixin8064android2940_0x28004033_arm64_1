package wi0;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.tencent.mm.live.core.view.LiveCameraFocusView;
import com.tencent.mm.live.core.view.LiveCameraOptionView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import w71.m;

/* loaded from: classes3.dex */
public final class c extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ LiveCameraOptionView f392184d;

    public c(LiveCameraOptionView liveCameraOptionView) {
        this.f392184d = liveCameraOptionView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        m2.j("LiveCameraOptionView", "onDoubleTap", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LiveCameraOptionView liveCameraOptionView = this.f392184d;
        if (jCurrentTimeMillis - liveCameraOptionView.f64602e > 1000) {
            b bVar = liveCameraOptionView.f64601d;
            if (bVar != null) {
                bVar.e(e16.getX(), e16.getY());
            }
            liveCameraOptionView.f64602e = System.currentTimeMillis();
        }
        ie0.a.i(false, this, "com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        o.g(e16, "e");
        m2.j("LiveCameraOptionView", "onSingleTapConfirmed", null);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        m2.j("LiveCameraOptionView", "onSingleTapUp", null);
        LiveCameraOptionView liveCameraOptionView = this.f392184d;
        b bVar = liveCameraOptionView.f64601d;
        if (bVar != null) {
            bVar.c(e16.getX(), e16.getY(), liveCameraOptionView.getWidth(), liveCameraOptionView.getHeight(), 400L);
        }
        LiveCameraFocusView liveCameraFocusView = liveCameraOptionView.f64605h;
        float x16 = e16.getX();
        float y16 = e16.getY();
        ViewGroup.LayoutParams layoutParams = liveCameraFocusView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = ((int) x16) - (liveCameraFocusView.f64596q / 2);
            marginLayoutParams.topMargin = ((int) y16) - (liveCameraFocusView.f64597r / 2);
            liveCameraFocusView.setLayoutParams(marginLayoutParams);
            liveCameraFocusView.setVisibility(0);
            liveCameraFocusView.f64587e = true;
            liveCameraFocusView.f64588f = false;
            liveCameraFocusView.f64589g = false;
            liveCameraFocusView.f64590h = System.currentTimeMillis();
            liveCameraFocusView.invalidate();
        }
        ie0.a.i(false, this, "com/tencent/mm/live/core/view/LiveCameraOptionView$initGestureDetecotr$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
