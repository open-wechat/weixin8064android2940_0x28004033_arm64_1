package j53;

import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;

/* loaded from: classes3.dex */
public final class h extends c {

    /* renamed from: d */
    public final /* synthetic */ PreviewGestureContainer f277329d;

    public h(PreviewGestureContainer previewGestureContainer) {
        this.f277329d = previewGestureContainer;
    }

    @Override // j53.c, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        this.f277329d.onDoubleTap(e16);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return this.f277329d.onFling(motionEvent, e26, f16, f17);
    }

    @Override // j53.c, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        super.onLongPress(e16);
        d gestureListener = this.f277329d.getGestureListener();
        if (gestureListener != null) {
            gestureListener.j(e16);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        this.f277329d.onScroll(motionEvent, e26, f16, f17);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        d gestureListener = this.f277329d.getGestureListener();
        if (gestureListener != null) {
            gestureListener.x(e16);
        }
        return super.onSingleTapConfirmed(e16);
    }
}
