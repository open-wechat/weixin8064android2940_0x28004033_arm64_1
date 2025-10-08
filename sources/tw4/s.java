package tw4;

import android.graphics.PointF;
import android.view.MotionEvent;

/* loaded from: classes13.dex */
public abstract class s {
    public static float a(MotionEvent motionEvent) {
        float fB = b(motionEvent, 0) - b(motionEvent, 1);
        float fC = c(motionEvent, 0) - c(motionEvent, 1);
        return (float) Math.sqrt((fB * fB) + (fC * fC));
    }

    public static float b(MotionEvent motionEvent, int i16) {
        return motionEvent.getPointerCount() >= 2 ? motionEvent.getX(i16) : motionEvent.getX();
    }

    public static float c(MotionEvent motionEvent, int i16) {
        return motionEvent.getPointerCount() >= 2 ? motionEvent.getY(i16) : motionEvent.getY();
    }

    public static void d(PointF pointF, MotionEvent motionEvent) {
        if (pointF == null || motionEvent == null) {
            return;
        }
        pointF.set((b(motionEvent, 0) + b(motionEvent, 1)) / 2.0f, (c(motionEvent, 0) + c(motionEvent, 1)) / 2.0f);
    }
}
