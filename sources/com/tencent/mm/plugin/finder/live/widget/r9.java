package com.tencent.mm.plugin.finder.live.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptMakeupView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r9 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ fa f113018d;

    public r9(fa faVar) {
        this.f113018d = faVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        androidx.lifecycle.j0 j0VarK4;
        kotlin.jvm.internal.o.g(e26, "e2");
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if ((v0Var == null || (j0VarK4 = v0Var.K4()) == null) ? false : kotlin.jvm.internal.o.b(j0VarK4.getValue(), Boolean.TRUE)) {
            return false;
        }
        fa faVar = this.f113018d;
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = faVar.f111788d;
        boolean z16 = true;
        if (!(finderLiveCameraOptMakeupView != null && finderLiveCameraOptMakeupView.isShown())) {
            return false;
        }
        float x16 = (motionEvent != null ? motionEvent.getX() : 0.0f) - e26.getX();
        float x17 = e26.getX() - (motionEvent != null ? motionEvent.getX() : 0.0f);
        if (Math.abs(f16) > 0.0f) {
            FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView2 = faVar.f111788d;
            if (x16 > 50.0f) {
                if (finderLiveCameraOptMakeupView2 != null) {
                    finderLiveCameraOptMakeupView2.d();
                }
            } else if (x17 <= 50.0f) {
                z16 = false;
            } else if (finderLiveCameraOptMakeupView2 != null) {
                finderLiveCameraOptMakeupView2.c();
            }
            if (z16 && finderLiveCameraOptMakeupView2 != null) {
                finderLiveCameraOptMakeupView2.rv.postDelayed(new com.tencent.mm.plugin.finder.live.view.n5(finderLiveCameraOptMakeupView2), 100L);
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        fa faVar = this.f113018d;
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = faVar.f111788d;
        if (finderLiveCameraOptMakeupView != null) {
            if (!finderLiveCameraOptMakeupView.isShown()) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
                return false;
            }
            if (e16.getY() < ah0.v.s(finderLiveCameraOptMakeupView.getRv())[1]) {
                faVar.c(true);
                di5.a aVar = faVar.f111789e;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }
        boolean zOnSingleTapUp = super.onSingleTapUp(e16);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptMakeupWidget$11", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
