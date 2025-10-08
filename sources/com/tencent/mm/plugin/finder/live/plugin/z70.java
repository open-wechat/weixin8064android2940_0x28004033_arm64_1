package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes3.dex */
public final class z70 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a80 f109234d;

    public z70(a80 a80Var) {
        this.f109234d = a80Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a80 a80Var = this.f109234d;
        Context context = a80Var.f3734d.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        a80Var.s1(activity != null ? activity.getIntent() : null);
    }
}
