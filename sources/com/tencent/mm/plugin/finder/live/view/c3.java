package com.tencent.mm.plugin.finder.live.view;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.finder.live.plugin.be0;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c3 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f109818d;

    public c3(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2) {
        this.f109818d = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        float x16 = (motionEvent != null ? motionEvent.getX() : 0.0f) - e26.getX();
        float x17 = e26.getX() - (motionEvent != null ? motionEvent.getX() : 0.0f);
        if (Math.abs(f16) > 0.0f) {
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f109818d;
            int iA0 = ph5.n0.a0(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems(), finderLiveCameraOptBeautyPowerfulDetailsViewV2.getSelectedEffect());
            boolean z16 = true;
            if (x16 > 50.0f) {
                if (iA0 < finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().size() - 1) {
                    finderLiveCameraOptBeautyPowerfulDetailsViewV2.setSelectedEffect(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().get(iA0 + 1));
                }
            } else if (x17 <= 50.0f) {
                z16 = false;
            } else if (iA0 > 0) {
                finderLiveCameraOptBeautyPowerfulDetailsViewV2.setSelectedEffect(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().get(iA0 - 1));
            }
            if (z16) {
                finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109436w.postDelayed(new b3(finderLiveCameraOptBeautyPowerfulDetailsViewV2), 100L);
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        be0 be0Var;
        com.tencent.mm.plugin.finder.live.plugin.t4 t4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        float y16 = e16.getY();
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f109818d;
        if (y16 < ah0.v.s(finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t)[1]) {
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.d(true);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434022u, "", null, 4, null);
            qb2.nc ncVar = qb2.nc.f334681a;
            k0 k0Var = qb2.nc.f334687d;
            if (k0Var != null && (t4Var = (com.tencent.mm.plugin.finder.live.plugin.t4) k0Var.getPlugin(com.tencent.mm.plugin.finder.live.plugin.t4.class)) != null) {
                t4Var.G1(true);
            }
            k0 k0Var2 = qb2.nc.f334687d;
            if (k0Var2 != null && (be0Var = (be0) k0Var2.getPlugin(be0.class)) != null) {
                be0Var.v1(true);
            }
        }
        boolean zOnSingleTapUp = super.onSingleTapUp(e16);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$6", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
