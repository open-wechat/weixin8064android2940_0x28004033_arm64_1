package com.tencent.mm.plugin.finder.live.view;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a5 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f109776d;

    public a5(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView) {
        this.f109776d = finderLiveCameraOptMakeupSubDetailsView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        float x16 = (motionEvent != null ? motionEvent.getX() : 0.0f) - e26.getX();
        float x17 = e26.getX() - (motionEvent != null ? motionEvent.getX() : 0.0f);
        if (Math.abs(f16) > 0.0f) {
            FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f109776d;
            int iA0 = ph5.n0.a0(finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems(), finderLiveCameraOptMakeupSubDetailsView.getSelectedEffect());
            boolean z16 = true;
            if (x16 > 50.0f) {
                if (iA0 < finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems().size() - 1) {
                    finderLiveCameraOptMakeupSubDetailsView.setSelectedEffect(finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems().get(iA0 + 1));
                }
            } else if (x17 <= 50.0f) {
                z16 = false;
            } else if (iA0 > 0) {
                finderLiveCameraOptMakeupSubDetailsView.setSelectedEffect(finderLiveCameraOptMakeupSubDetailsView.getSubMakeupItems().get(iA0 - 1));
            }
            if (z16) {
                finderLiveCameraOptMakeupSubDetailsView.f109468t.postDelayed(new z4(finderLiveCameraOptMakeupSubDetailsView), 100L);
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        float y16 = e16.getY();
        FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView = this.f109776d;
        if (y16 < ah0.v.s(finderLiveCameraOptMakeupSubDetailsView.f109467s)[1]) {
            kotlinx.coroutines.q2 q2Var = finderLiveCameraOptMakeupSubDetailsView.f109470v;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            di5.a aVar = finderLiveCameraOptMakeupSubDetailsView.onBackClick;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        boolean zOnSingleTapUp = super.onSingleTapUp(e16);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupSubDetailsView$5", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
