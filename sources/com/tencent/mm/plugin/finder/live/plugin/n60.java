package com.tencent.mm.plugin.finder.live.plugin;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class n60 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y60 f107529d;

    public n60(y60 y60Var) {
        this.f107529d = y60Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveScreenClearPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        y60 y60Var = this.f107529d;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            y60Var.B = (int) motionEvent.getX();
            y60Var.C = (int) motionEvent.getY();
            y60Var.f109094s = SystemClock.elapsedRealtime();
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            if (y60Var.f109094s > 0) {
                int x16 = (int) motionEvent.getX();
                int y16 = (int) motionEvent.getY();
                int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
                if (Math.abs(x16 - y60Var.B) > scaledTouchSlop || Math.abs(y16 - y60Var.C) > scaledTouchSlop) {
                    kotlinx.coroutines.q2 q2Var = y60Var.E;
                    if (q2Var != null) {
                        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    }
                } else {
                    StringBuilder sb6 = new StringBuilder("[ACTION_UP] doubleClickJob = ");
                    sb6.append(y60Var.E);
                    sb6.append(", isActive = ");
                    kotlinx.coroutines.q2 q2Var2 = y60Var.E;
                    sb6.append(q2Var2 != null ? Boolean.valueOf(q2Var2.a()) : null);
                    sb6.append(", screenClear = ");
                    sb6.append(((zd2.v0) y60Var.P0(zd2.v0.class)).D1);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", sb6.toString(), null);
                    if (((zd2.v0) y60Var.P0(zd2.v0.class)).D1 || ((zd2.v0) y60Var.P0(zd2.v0.class)).Q) {
                        y60.z1(y60Var, null, motionEvent, 1, null);
                    } else {
                        kotlinx.coroutines.q2 q2Var3 = y60Var.E;
                        boolean z16 = false;
                        if (q2Var3 != null && q2Var3.a()) {
                            z16 = true;
                        }
                        if (z16) {
                            kotlinx.coroutines.q2 q2Var4 = y60Var.E;
                            if (q2Var4 != null) {
                                kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
                            }
                            y60Var.getClass();
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", "screenDoubleClickLogic", null);
                            y62.ge geVar = (y62.ge) y60Var.T0(y62.ge.class);
                            if (geVar != null) {
                                geVar.N3(x16, y16);
                            }
                        } else {
                            kotlinx.coroutines.q2 q2Var5 = y60Var.E;
                            if (q2Var5 != null) {
                                kotlinx.coroutines.o2.a(q2Var5, null, 1, null);
                            }
                            y60 y60Var2 = this.f107529d;
                            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                            y60Var2.E = ld2.u.n(y60Var2, kotlinx.coroutines.internal.b0.f293133a, null, new m60(y60Var2, motionEvent, null), 2, null);
                        }
                    }
                }
            }
            y60Var.f109094s = -1L;
        }
        y60.s1(y60Var, motionEvent);
        LinkedList linkedList = y60Var.f109095t;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((View.OnTouchListener) it.next()).onTouch(view, motionEvent);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveScreenClearPlugin$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
