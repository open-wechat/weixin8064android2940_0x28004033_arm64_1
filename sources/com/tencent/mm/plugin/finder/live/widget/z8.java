package com.tencent.mm.plugin.finder.live.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class z8 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ p9 f113777d;

    public z8(p9 p9Var) {
        this.f113777d = p9Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        di5.l lVar;
        di5.l lVar2;
        androidx.lifecycle.j0 j0VarK4;
        kotlin.jvm.internal.o.g(e26, "e2");
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if ((v0Var == null || (j0VarK4 = v0Var.K4()) == null) ? false : kotlin.jvm.internal.o.b(j0VarK4.getValue(), Boolean.TRUE)) {
            return false;
        }
        float x16 = (motionEvent != null ? motionEvent.getX() : 0.0f) - e26.getX();
        float x17 = e26.getX() - (motionEvent != null ? motionEvent.getX() : 0.0f);
        if (Math.abs(f16) > 0.0f) {
            boolean z16 = true;
            p9 p9Var = this.f113777d;
            if (x16 > 50.0f) {
                int iA0 = ph5.n0.a0(p9Var.f112800j, p9Var.f112801k);
                if (iA0 < p9Var.f112800j.size() - 1 && (lVar2 = p9Var.f112803m) != null) {
                    Object obj = p9Var.f112800j.get(iA0 + 1);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    ((v8) lVar2).invoke(obj);
                }
            } else if (x17 > 50.0f) {
                int iA02 = ph5.n0.a0(p9Var.f112800j, p9Var.f112801k);
                if (iA02 > 0 && (lVar = p9Var.f112803m) != null) {
                    Object obj2 = p9Var.f112800j.get(iA02 - 1);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    ((v8) lVar).invoke(obj2);
                }
            } else {
                z16 = false;
            }
            if (z16) {
                p9Var.f112798h.notifyDataSetChanged();
                p9Var.d();
                p9Var.f112797g.post(new x8(p9Var));
                p9Var.f112797g.postDelayed(new y8(p9Var), 100L);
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        zd2.v0 v0Var;
        androidx.lifecycle.j0 j0VarK4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        float y16 = e16.getY();
        p9 p9Var = this.f113777d;
        kotlin.jvm.internal.o.f(p9Var.f112795e, "access$getSeekBar$p(...)");
        if (y16 < ah0.v.s(r2)[1]) {
            p9Var.getClass();
            ah0.v.V(new h9(p9Var, null));
            androidx.lifecycle.k0 k0Var = p9Var.f112810t;
            if (k0Var != null && (v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class)) != null && (j0VarK4 = v0Var.K4()) != null) {
                j0VarK4.removeObserver(k0Var);
            }
            p9Var.f112810t = null;
            di5.a aVar = p9Var.f112805o;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        boolean zOnSingleTapUp = super.onSingleTapUp(e16);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
