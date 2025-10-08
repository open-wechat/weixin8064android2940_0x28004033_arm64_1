package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes6.dex */
public final class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f176957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.m f176958e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f176959f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f176960g;

    public b6(Activity activity, gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f176957d = activity;
        this.f176958e = mVar;
        this.f176959f = vVar;
        this.f176960g = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj4.m mVar;
        com.tencent.mm.plugin.webview.permission.v vVar;
        Activity activity = this.f176957d;
        if (activity == null || activity.isFinishing() || (mVar = this.f176958e) == null || (vVar = this.f176959f) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f176960g, "download_succ");
    }
}
