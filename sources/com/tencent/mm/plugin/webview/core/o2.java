package com.tencent.mm.plugin.webview.core;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes6.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f171871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f171872e;

    public o2(c3 c3Var, Uri uri) {
        this.f171871d = c3Var;
        this.f171872e = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        Context activityContextIfHas = this.f171871d.f171880a.getActivityContextIfHas();
        ((cs.c) i0Var).getClass();
        if (activityContextIfHas == null || (uri = this.f171872e) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp failed, context or uri is null.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "try to launchApp with uri.", null);
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        com.tencent.mm.pluginsdk.model.app.w.u(activityContextIfHas, intent, null, null, null);
    }
}
