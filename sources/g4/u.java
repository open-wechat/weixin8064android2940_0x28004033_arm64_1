package g4;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final s f235952a;

    public u(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.f235952a = new t(context, onGestureListener, null);
    }

    public boolean a(MotionEvent motionEvent) {
        GestureDetector gestureDetector = ((t) this.f235952a).f235947a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "androidx/core/view/GestureDetectorCompat$GestureDetectorCompatImplJellybeanMr2", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "androidx/core/view/GestureDetectorCompat$GestureDetectorCompatImplJellybeanMr2", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}
