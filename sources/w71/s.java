package w71;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.base.AppBrandViewMotionCompat;

/* loaded from: classes8.dex */
public abstract class s {
    public static boolean a(ViewGroup viewGroup, MotionEvent motionEvent, boolean z16, View view, int i16) {
        MotionEvent motionEventObtain;
        if (view == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (z16 || action == 3) {
            motionEvent.setAction(3);
            boolean zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
            motionEvent.setAction(action);
            return zDispatchTouchEvent;
        }
        int pointerCount = motionEvent.getPointerCount();
        int pointerId = 0;
        for (int i17 = 0; i17 < pointerCount; i17++) {
            pointerId |= 1 << motionEvent.getPointerId(i17);
        }
        int i18 = i16 & pointerId;
        if (i18 == 0) {
            return false;
        }
        boolean zIsIdentity = view.getMatrix().isIdentity();
        if (i18 != pointerId) {
            MotionEvent motionEventC = AppBrandViewMotionCompat.c(motionEvent, i18);
            motionEventObtain = motionEventC == null ? MotionEvent.obtain(motionEvent) : motionEventC;
        } else {
            if (zIsIdentity) {
                float scrollX = viewGroup.getScrollX() - view.getLeft();
                float scrollY = viewGroup.getScrollY() - view.getTop();
                motionEvent.offsetLocation(scrollX, scrollY);
                boolean zDispatchTouchEvent2 = view.dispatchTouchEvent(motionEvent);
                motionEvent.offsetLocation(-scrollX, -scrollY);
                return zDispatchTouchEvent2;
            }
            motionEventObtain = MotionEvent.obtain(motionEvent);
        }
        motionEventObtain.offsetLocation(viewGroup.getScrollX() - view.getLeft(), viewGroup.getScrollY() - view.getTop());
        if (!zIsIdentity) {
            Matrix matrix = (Matrix) view.getTag(R.id.a36);
            if (matrix == null) {
                matrix = new Matrix();
                view.setTag(R.id.a36, matrix);
            }
            view.getMatrix().invert(matrix);
            motionEventObtain.transform(matrix);
        }
        boolean zDispatchTouchEvent3 = view.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zDispatchTouchEvent3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(ViewGroup viewGroup, MotionEvent motionEvent) {
        int childCount = viewGroup.getChildCount();
        int pointerId = viewGroup.isMotionEventSplittingEnabled() ? 1 << motionEvent.getPointerId(motionEvent.getActionIndex()) : -1;
        for (int i16 = childCount - 1; i16 >= 0; i16--) {
            View childAt = viewGroup.getChildAt(i16);
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            if (AppBrandViewMotionCompat.a(childAt) && AppBrandViewMotionCompat.b(viewGroup, x16, y16, childAt, null) && childAt.isDuplicateParentStateEnabled()) {
                a(viewGroup, motionEvent, false, childAt, pointerId);
                if ((childAt instanceof c41.j) && ((c41.j) childAt).a()) {
                    return;
                }
            }
        }
    }

    public static r c(View view) {
        view.getLocationOnScreen(new int[2]);
        return new r(0, r0[0], r0[1]);
    }
}
