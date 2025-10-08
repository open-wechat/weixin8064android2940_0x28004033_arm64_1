package g4;

import android.view.MotionEvent;

/* loaded from: classes12.dex */
public abstract class f0 {
    public static boolean a(MotionEvent motionEvent, int i16) {
        return (motionEvent.getSource() & i16) == i16;
    }
}
