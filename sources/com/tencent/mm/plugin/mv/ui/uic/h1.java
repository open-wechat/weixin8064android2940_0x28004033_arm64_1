package com.tencent.mm.plugin.mv.ui.uic;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class h1 implements GestureDetector.OnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f142341d;

    public h1(s1 s1Var) {
        this.f142341d = s1Var;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        int rawY = (int) e16.getRawY();
        s1 s1Var = this.f142341d;
        boolean z16 = rawY > s1Var.E3().getLastVisibleItemPos()[1] + is4.a.b(s1Var.getContext(), 20);
        boolean z17 = ((int) e16.getRawY()) < s1Var.E3().getFirstVisibleItemPos()[1] - is4.a.b(s1Var.getContext(), 20);
        boolean z18 = ((int) e16.getRawY()) >= s1Var.E3().getFirstVisibleItemPos()[1] - is4.a.b(s1Var.getContext(), 40) && ((int) e16.getRawY()) <= s1Var.E3().getFirstVisibleItemPos()[1] - is4.a.b(s1Var.getContext(), 8);
        if (!z16 && !z17 && !z18) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (s1Var.E3().isShowLyricPrelude && z18) {
            com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "onSingleTapUp restartMusic", null);
            s1Var.getClass();
            iv0.m.h(0);
            if (iv0.m.c()) {
                iv0.m.g();
            } else {
                iv0.r rVarB = iv0.m.b();
                if (rVarB != null) {
                    rVarB.D = 0;
                }
                ca3.t.g().d(rVarB);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "onSingleTapUp hideFullLyric", null);
            s1Var.F3();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return true;
    }
}
