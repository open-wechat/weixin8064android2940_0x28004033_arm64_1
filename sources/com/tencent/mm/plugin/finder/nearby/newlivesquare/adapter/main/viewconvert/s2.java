package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes9.dex */
public final class s2 extends wg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t2 f114990e;

    public s2(c75.s0 s0Var, t2 t2Var) {
        this.f114989d = s0Var;
        this.f114990e = t2Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        c75.s0 s0Var = this.f114989d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("LivingTitleConvert", "#lifeCallback-onActivityDestroyed", null);
            this.f114990e.n(s0Var);
        }
    }
}
