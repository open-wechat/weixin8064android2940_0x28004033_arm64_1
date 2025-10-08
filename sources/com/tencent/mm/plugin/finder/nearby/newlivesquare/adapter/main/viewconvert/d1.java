package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes9.dex */
public final class d1 extends wg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f114695e;

    public d1(c75.s0 s0Var, l1 l1Var) {
        this.f114694d = s0Var;
        this.f114695e = l1Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        c75.s0 s0Var = this.f114694d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (a(activity, context)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingListConvert", "#lifeCallback-onActivityDestroyed", null);
            this.f114695e.o(s0Var);
        }
    }
}
