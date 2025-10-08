package tw4;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.base.HorizontalListViewV2;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class a0 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalListViewV2 f367562d;

    public a0(HorizontalListViewV2 horizontalListViewV2, x xVar) {
        this.f367562d = horizontalListViewV2;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f367562d.g(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        this.f367562d.h(motionEvent, motionEvent2, f16, f17);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        int i16 = HorizontalListViewV2.H;
        HorizontalListViewV2 horizontalListViewV2 = this.f367562d;
        horizontalListViewV2.k();
        int iD = horizontalListViewV2.d((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iD >= 0 && !horizontalListViewV2.C) {
            View childAt = horizontalListViewV2.getChildAt(iD);
            AdapterView.OnItemLongClickListener onItemLongClickListener = horizontalListViewV2.getOnItemLongClickListener();
            if (onItemLongClickListener != null) {
                HorizontalListViewV2 horizontalListViewV22 = this.f367562d;
                int i17 = horizontalListViewV22.f185688u + iD;
                if (onItemLongClickListener.onItemLongClick(horizontalListViewV22, childAt, i17, horizontalListViewV22.f185677g.getItemId(i17))) {
                    horizontalListViewV2.performHapticFeedback(0);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        Boolean bool = Boolean.TRUE;
        int i16 = HorizontalListViewV2.H;
        HorizontalListViewV2 horizontalListViewV2 = this.f367562d;
        horizontalListViewV2.i(bool);
        horizontalListViewV2.setCurrentScrollState(b0.SCROLL_STATE_TOUCH_SCROLL);
        horizontalListViewV2.k();
        horizontalListViewV2.f185685r += (int) f16;
        HorizontalListViewV2.b(horizontalListViewV2, Math.round(f16));
        horizontalListViewV2.requestLayout();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        int i16 = HorizontalListViewV2.H;
        HorizontalListViewV2 horizontalListViewV2 = this.f367562d;
        horizontalListViewV2.k();
        AdapterView.OnItemClickListener onItemClickListener = horizontalListViewV2.getOnItemClickListener();
        int iD = horizontalListViewV2.d((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iD >= 0 && !horizontalListViewV2.C) {
            View childAt = horizontalListViewV2.getChildAt(iD);
            HorizontalListViewV2 horizontalListViewV22 = this.f367562d;
            int i17 = horizontalListViewV22.f185688u + iD;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(horizontalListViewV22, childAt, i17, horizontalListViewV22.f185677g.getItemId(i17));
                return true;
            }
        }
        View.OnClickListener onClickListener = horizontalListViewV2.E;
        if (onClickListener == null || horizontalListViewV2.C) {
            return false;
        }
        onClickListener.onClick(horizontalListViewV2);
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/ui/base/HorizontalListViewV2$GestureListener", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
