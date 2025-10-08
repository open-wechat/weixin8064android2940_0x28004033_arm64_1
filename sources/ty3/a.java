package ty3;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f368093d;

    public a(g gVar) {
        this.f368093d = gVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onContextClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onContextClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        SnsMethodCalculate.markStartTimeMs("access$setLongPress$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        this.f368093d.f368153o = true;
        SnsMethodCalculate.markEndTimeMs("access$setLongPress$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        super.onLongPress(e16);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        kotlin.jvm.internal.o.g(e26, "e2");
        if (motionEvent != null) {
            SnsMethodCalculate.markStartTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
            g gVar = this.f368093d;
            FlexibleVideoView flexibleVideoView = gVar.f368148g;
            SnsMethodCalculate.markEndTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
            if (flexibleVideoView == null) {
                SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
                return false;
            }
            float rawX = e26.getRawX() - motionEvent.getRawX();
            float rawY = e26.getRawY() - motionEvent.getRawY();
            if (Math.abs(rawX) <= flexibleVideoView.getWidth() && Math.abs(rawY) <= flexibleVideoView.getHeight()) {
                SnsMethodCalculate.markStartTimeMs("access$getScaled$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
                boolean z16 = gVar.f368151m;
                SnsMethodCalculate.markEndTimeMs("access$getScaled$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
                if (z16) {
                    flexibleVideoView.setTranslationX(rawX);
                    flexibleVideoView.setTranslationY(rawY);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        kotlin.jvm.internal.o.g(e16, "e");
        SnsMethodCalculate.markStartTimeMs("access$runExitAnimation", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        this.f368093d.D3();
        SnsMethodCalculate.markEndTimeMs("access$runExitAnimation", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$gestureDetector$1");
        return zOnSingleTapUp;
    }
}
