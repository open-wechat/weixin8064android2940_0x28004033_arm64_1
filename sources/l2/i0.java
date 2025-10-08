package l2;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public abstract class i0 {
    public static final void a(l lVar, long j16, di5.l lVar2, boolean z16) {
        g gVar = lVar.f295201b;
        MotionEvent motionEvent = gVar != null ? gVar.f295176b.f295262b : null;
        if (motionEvent == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.".toString());
        }
        int action = motionEvent.getAction();
        if (z16) {
            motionEvent.setAction(3);
        }
        motionEvent.offsetLocation(-z1.e.c(j16), -z1.e.d(j16));
        lVar2.invoke(motionEvent);
        motionEvent.offsetLocation(z1.e.c(j16), z1.e.d(j16));
        motionEvent.setAction(action);
    }
}
