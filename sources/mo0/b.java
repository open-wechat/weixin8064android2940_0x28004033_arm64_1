package mo0;

import android.view.MotionEvent;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import tw4.w5;

/* loaded from: classes12.dex */
public final class b extends w5 {

    /* renamed from: d */
    public final /* synthetic */ e f306025d;

    public b(e eVar) {
        this.f306025d = eVar;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        o.g(e16, "e");
        float x16 = e16.getX();
        float y16 = e16.getY();
        e eVar = this.f306025d;
        Iterator it = eVar.f306036f.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onDoubleTap(x16, y16);
        }
        return eVar.f306034d;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        o.g(e16, "e");
        return this.f306025d.f306034d;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        if (motionEvent2 == null) {
            return false;
        }
        int pointerCount = motionEvent2.getPointerCount();
        e eVar = this.f306025d;
        if (eVar.f306035e == d.f306028e || pointerCount > 1) {
            return false;
        }
        motionEvent2.getPointerCount();
        Iterator it = eVar.f306036f.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f16, f17);
        }
        return eVar.f306034d;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        o.g(e16, "e");
        return false;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        o.g(e16, "e");
        float x16 = e16.getX();
        float y16 = e16.getY();
        Iterator it = this.f306025d.f306036f.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onSingleTap(x16, y16);
        }
        return true;
    }
}
