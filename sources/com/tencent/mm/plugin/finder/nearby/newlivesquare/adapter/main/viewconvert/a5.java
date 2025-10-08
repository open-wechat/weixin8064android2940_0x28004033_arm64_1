package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class a5 extends wg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f114655e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m5 f114656f;

    public a5(c75.s0 s0Var, x4 x4Var, m5 m5Var) {
        this.f114654d = s0Var;
        this.f114655e = x4Var;
        this.f114656f = m5Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        c75.s0 s0Var = this.f114654d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "#lifeCallback-onActivityDestroyed autoPlayManager=" + this.f114655e.f115077d, null);
            this.f114656f.o(s0Var);
        }
    }

    @Override // wg2.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Context context = this.f114654d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            StringBuilder sb6 = new StringBuilder("#lifeCallback-onActivityStopped autoPlayManager=");
            x4 x4Var = this.f114655e;
            sb6.append(x4Var.f115077d);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", sb6.toString(), null);
            fg2.i0 i0Var = x4Var.f115077d;
            if (i0Var != null) {
                i0Var.m();
            }
            fg2.i0 i0Var2 = x4Var.f115077d;
            if (i0Var2 != null) {
                y00.i0.a(i0Var2, null, 1, null);
            }
        }
    }

    @Override // wg2.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) throws JSONException {
        kotlin.jvm.internal.o.g(activity, "activity");
        Context context = this.f114654d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            StringBuilder sb6 = new StringBuilder("#lifeCallback-onActivityStarted autoPlayManager=");
            x4 x4Var = this.f114655e;
            sb6.append(x4Var.f115077d);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", sb6.toString(), null);
            fg2.i0 i0Var = x4Var.f115077d;
            if (i0Var == null || i0Var.f229089r) {
                return;
            }
            i0Var.g();
        }
    }
}
