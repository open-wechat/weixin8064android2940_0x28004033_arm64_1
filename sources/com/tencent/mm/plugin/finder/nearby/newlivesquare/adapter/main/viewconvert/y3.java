package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes9.dex */
public final class y3 extends wg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f115087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f115088e;

    public y3(c75.s0 s0Var, h4 h4Var) {
        this.f115087d = s0Var;
        this.f115088e = h4Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        c75.s0 s0Var = this.f115087d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RecentWatchListConvert", "#lifeCallback-onActivityDestroyed", null);
            this.f115088e.n(s0Var);
        }
    }
}
