package com.tencent.mm.plugin.appbrand.launching;

import android.app.Activity;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f80552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.launching.p f80553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f80554f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandLaunchErrorAction f80555g;

    public z(AppBrandLaunchErrorAction appBrandLaunchErrorAction, Activity activity, com.tencent.luggage.sdk.launching.p pVar, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        this.f80555g = appBrandLaunchErrorAction;
        this.f80552d = activity;
        this.f80553e = pVar;
        this.f80554f = k6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r4 = this;
            android.app.Activity r0 = r4.f80552d
            if (r0 == 0) goto L10
            boolean r1 = r0.isFinishing()
            if (r1 != 0) goto L10
            boolean r1 = r0.isDestroyed()
            if (r1 == 0) goto L12
        L10:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L12:
            com.tencent.luggage.sdk.launching.p[] r1 = com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction.f79466f
            com.tencent.luggage.sdk.launching.p r2 = r4.f80553e
            boolean r1 = ym5.a.b(r1, r2)
            if (r1 == 0) goto L1d
            return
        L1d:
            com.tencent.mm.plugin.appbrand.k6 r1 = r4.f80554f
            java.lang.String r2 = "handleAsync"
            com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction r3 = r4.f80555g
            r3.a(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.z.run():void");
    }
}
