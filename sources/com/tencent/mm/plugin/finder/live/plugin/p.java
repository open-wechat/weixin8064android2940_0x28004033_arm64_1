package com.tencent.mm.plugin.finder.live.plugin;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f107771d;

    public p(n0 n0Var) {
        this.f107771d = n0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        y60 y60Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdVideoPlugin$enableTouchEvent$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        n0 n0Var = this.f107771d;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            n0Var.f107490q = SystemClock.elapsedRealtime();
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            if (n0Var.f107490q > 0 && SystemClock.elapsedRealtime() - n0Var.f107490q <= ViewConfiguration.getTapTimeout() && (y60Var = (y60) n0Var.W0(y60.class)) != null) {
                y60.z1(y60Var, null, motionEvent, 1, null);
            }
            n0Var.f107490q = -1L;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdVideoPlugin$enableTouchEvent$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
