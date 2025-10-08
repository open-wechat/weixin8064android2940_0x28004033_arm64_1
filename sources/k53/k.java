package k53;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k extends e {

    /* renamed from: c */
    public VelocityTracker f286354c;

    /* renamed from: d */
    public final GestureDetector f286355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super("move");
        kotlin.jvm.internal.o.g(context, "context");
        this.f286355d = new GestureDetector(context, new j(this));
    }

    @Override // k53.e
    public boolean b(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ((ArrayList) this.f286350b).clear();
        if (this.f286354c == null) {
            this.f286354c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f286354c;
        if (velocityTracker == null) {
            return false;
        }
        velocityTracker.addMovement(MotionEvent.obtain(event));
        velocityTracker.computeCurrentVelocity(1000);
        GestureDetector gestureDetector = this.f286355d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/media/view/gesture/controller/MoveController", "handleSyncTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/media/view/gesture/controller/MoveController", "handleSyncTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (event.getAction() == 1) {
            a(new l(t.f286390p, null, event, 0.0f, 0.0f, 26, null));
            a(new l(t.f286389o, null, event, 0.0f, 0.0f, 26, null));
        }
        return false;
    }

    @Override // k53.e
    public void e() {
        this.f286354c = VelocityTracker.obtain();
    }
}
