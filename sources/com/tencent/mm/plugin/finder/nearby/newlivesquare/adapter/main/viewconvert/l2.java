package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public final class l2 extends wg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f114861e;

    public l2(c75.s0 s0Var, q2 q2Var) {
        this.f114860d = s0Var;
        this.f114861e = q2Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        c75.s0 s0Var = this.f114860d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "#lifeCallback-onActivityDestroyed", null);
            this.f114861e.q(s0Var);
        }
    }

    @Override // wg2.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Context context = this.f114860d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "#lifeCallback-onActivityResumed", null);
        }
    }
}
