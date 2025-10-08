package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public final class o4 extends wg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p4 f114927e;

    public o4(c75.s0 s0Var, p4 p4Var) {
        this.f114926d = s0Var;
        this.f114927e = p4Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        c75.s0 s0Var = this.f114926d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("RelatedLivingConvert", "#lifeCallback-onActivityDestroyed", null);
            this.f114927e.o(s0Var);
        }
    }

    @Override // wg2.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Context context = this.f114926d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("RelatedLivingConvert", "#lifeCallback-onActivityResumed", null);
        }
    }
}
