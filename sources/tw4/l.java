package tw4;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.tencent.mm.ui.base.DragDownContainer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ DragDownContainer f367714d;

    public l(DragDownContainer dragDownContainer) {
        this.f367714d = dragDownContainer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/DragDownContainer$touchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(event, "event");
        MotionEvent.actionToString(event.getAction());
        DragDownContainer dragDownContainer = this.f367714d;
        VelocityTracker velocityTrackerObtain = dragDownContainer.f185638i;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            dragDownContainer.f185638i = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(event);
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x16 = event.getX() - dragDownContainer.f185634e;
                    float y16 = event.getY() - dragDownContainer.f185635f;
                    velocityTrackerObtain.computeCurrentVelocity(1000);
                    int xVelocity = (int) velocityTrackerObtain.getXVelocity();
                    int yVelocity = (int) velocityTrackerObtain.getYVelocity();
                    if ((Math.abs(x16) > 250.0f || Math.abs(yVelocity) <= Math.abs(xVelocity) || yVelocity <= 0) && !dragDownContainer.f185639m) {
                        dragDownContainer.f185639m = false;
                    } else {
                        dragDownContainer.a(x16, y16);
                        dragDownContainer.f185639m = true;
                    }
                    if (y16 > 200.0f) {
                        dragDownContainer.f185640n = false;
                    } else {
                        dragDownContainer.f185640n = true;
                    }
                    if (dragDownContainer.f185638i != null) {
                        velocityTrackerObtain.recycle();
                        dragDownContainer.f185638i = null;
                    }
                }
            } else if (dragDownContainer.f185640n) {
                dragDownContainer.a(0.0f, 0.0f);
                dragDownContainer.f185639m = false;
            } else if (dragDownContainer.f185639m) {
                Context context = dragDownContainer.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.finishAfterTransition();
                    activity.overridePendingTransition(0, 0);
                }
                dragDownContainer.f185639m = false;
            }
        } else {
            dragDownContainer.f185634e = event.getX();
            dragDownContainer.f185635f = event.getY();
        }
        boolean z16 = dragDownContainer.f185639m;
        ie0.a.i(z16, this, "com/tencent/mm/ui/base/DragDownContainer$touchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
