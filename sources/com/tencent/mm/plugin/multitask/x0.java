package com.tencent.mm.plugin.multitask;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class x0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f141797d;

    public x0(i1 i1Var) {
        this.f141797d = i1Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j(this.f141797d.f141636d, "onActivityCreated : %s", activity.toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = activity instanceof AppCompatActivity;
        i1 i1Var = this.f141797d;
        if (z16) {
            r93.c cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(activity);
            boolean z17 = false;
            if (cVarDa != null && ((MultiTaskUIC) cVarDa).B3()) {
                z17 = true;
            }
            if (z17) {
                m2.j(i1Var.f141636d, "onActivityResumed activity:{" + activity + "} canShowFloatBall true", null);
                ((p1) bv4.n0.c(p1.class)).ma().a();
                m0.b(((p1) bv4.n0.c(p1.class)).ma(), null, null, 3, null);
                return;
            }
        }
        m2.j(i1Var.f141636d, "onActivityResumed activity:{" + activity + "} canShowFloatBall false", null);
        m0.d(((p1) bv4.n0.c(p1.class)).ma(), null, null, 3, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }
}
