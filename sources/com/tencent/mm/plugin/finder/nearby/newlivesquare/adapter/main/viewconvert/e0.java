package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class e0 extends wg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f114714e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f114715f;

    public e0(c75.s0 s0Var, x xVar, i0 i0Var) {
        this.f114713d = s0Var;
        this.f114714e = xVar;
        this.f114715f = i0Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        c75.s0 s0Var = this.f114713d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("BigBannerListConvert", "#lifeCallback-onActivityDestroyed autoPlayManager=" + this.f114714e.f115061f, null);
            this.f114715f.n(s0Var);
        }
    }

    @Override // wg2.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Context context = this.f114713d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            StringBuilder sb6 = new StringBuilder("#lifeCallback-onActivityStopped autoPlayManager=");
            x xVar = this.f114714e;
            sb6.append(xVar.f115061f);
            com.tencent.mm.sdk.platformtools.m2.j("BigBannerListConvert", sb6.toString(), null);
            fg2.i0 i0Var = xVar.f115061f;
            if (i0Var != null) {
                i0Var.m();
            }
            fg2.i0 i0Var2 = xVar.f115061f;
            if (i0Var2 != null) {
                y00.i0.a(i0Var2, null, 1, null);
            }
        }
    }

    @Override // wg2.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) throws JSONException {
        kotlin.jvm.internal.o.g(activity, "activity");
        Context context = this.f114713d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            StringBuilder sb6 = new StringBuilder("#lifeCallback-onActivityStarted autoPlayManager=");
            x xVar = this.f114714e;
            sb6.append(xVar.f115061f);
            com.tencent.mm.sdk.platformtools.m2.j("BigBannerListConvert", sb6.toString(), null);
            fg2.i0 i0Var = xVar.f115061f;
            if (i0Var == null || i0Var.f229089r) {
                return;
            }
            i0Var.g();
        }
    }
}
