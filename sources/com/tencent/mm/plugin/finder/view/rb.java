package com.tencent.mm.plugin.finder.view;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class rb extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveBubbleLayoutCompatSlideEnter f124913d;

    public rb(FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter) {
        this.f124913d = finderLiveBubbleLayoutCompatSlideEnter;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter = this.f124913d;
        FrameLayout frameLayout = finderLiveBubbleLayoutCompatSlideEnter.D;
        if (frameLayout == null) {
            return false;
        }
        float x16 = ((int) frameLayout.getX()) - f16;
        float width = finderLiveBubbleLayoutCompatSlideEnter.getWidth();
        if (x16 > width) {
            x16 = width;
        }
        if (x16 < 0.0f) {
            x16 = 0.0f;
        }
        frameLayout.setX(x16);
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/finder/view/FinderLiveBubbleLayoutCompatSlideEnter$init$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
