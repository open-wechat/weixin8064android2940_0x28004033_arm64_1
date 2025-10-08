package com.tencent.mm.plugin.appbrand;

import android.util.DisplayMetrics;
import android.view.View;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class dd implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandInitConfigWC f73152d;

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandStatObject f73153e;

    /* renamed from: f, reason: collision with root package name */
    public final int f73154f;

    /* renamed from: g, reason: collision with root package name */
    public final j11.v0 f73155g;

    public dd(BindRemoteServiceData data, j11.v0 v0Var) {
        kotlin.jvm.internal.o.g(data, "data");
        AppBrandInitConfigWC config = data.f70540d;
        kotlin.jvm.internal.o.g(config, "config");
        AppBrandStatObject stat = data.f70541e;
        kotlin.jvm.internal.o.g(stat, "stat");
        this.f73152d = config;
        this.f73153e = stat;
        this.f73154f = data.f70542f;
        this.f73155g = v0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.appbrand.k6 r4, com.tencent.mm.plugin.appbrand.dd r5) {
        /*
            com.tencent.mm.plugin.appbrand.xb r0 = r4.f70464e
            boolean r1 = r0 instanceof com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC
            r2 = 0
            if (r1 == 0) goto La
            com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC r0 = (com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L13
            boolean r0 = r0.f70518v
            r1 = 1
            if (r0 != r1) goto L13
            goto L14
        L13:
            r1 = 0
        L14:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "run() callbackOnPreRenderComplete id:"
            r0.<init>(r3)
            int r3 = r5.f73154f
            r0.append(r3)
            java.lang.String r3 = ", appId:"
            r0.append(r3)
            java.lang.String r3 = r4.f70470m
            r0.append(r3)
            java.lang.String r3 = ", instanceId:"
            r0.append(r3)
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r3 = r4.a0()
            java.lang.String r3 = r3.f28808w
            r0.append(r3)
            java.lang.String r3 = ", hasResumedContainer:"
            r0.append(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "MicroMsg.AppBrandPreRenderColdStartService.RemoteLoader"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            if (r1 == 0) goto L55
            j11.v0 r4 = r5.f73155g
            if (r4 == 0) goto L62
            r5 = -2
            r0 = 2
            j11.v0.b(r4, r5, r2, r0, r2)
            goto L62
        L55:
            r4.I()
            com.tencent.mm.plugin.appbrand.v1.c(r4)
            j11.v0 r4 = r5.f73155g
            if (r4 == 0) goto L62
            r4.onSuccess()
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.dd.a(com.tencent.mm.plugin.appbrand.k6, com.tencent.mm.plugin.appbrand.dd):void");
    }

    public static final void b(k6 k6Var, dd ddVar) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreRenderColdStartService.RemoteLoader", "run() waitForRuntimeInitReady id:" + ddVar.f73154f + ", appId:" + k6Var.f70470m + ", instanceId:" + ddVar.f73152d.f28808w, null);
        ad adVar = new ad(k6Var, ddVar);
        if (k6Var.S) {
            adVar.a();
        } else {
            k6Var.F.add(adVar);
        }
        bd bdVar = new bd(ddVar);
        yd ydVar = k6Var.G;
        if (!ydVar.f86914b.get()) {
            ydVar.f86913a.add(bdVar);
        }
        synchronized (k6Var) {
            z16 = k6Var.T;
        }
        if (!z16) {
            k6Var.z0();
        }
        nb1.g gVarK0 = k6Var.k0();
        kotlin.jvm.internal.o.e(gVarK0, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.platform.window.fake.PreRenderCustomWindowAndroid");
        DisplayMetrics vDisplayMetrics = ((ob1.a) gVarK0).getVDisplayMetrics();
        k6Var.f70478r.measure(View.MeasureSpec.makeMeasureSpec(vDisplayMetrics.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(vDisplayMetrics.heightPixels, Integer.MIN_VALUE));
        k6Var.e1(new cd(k6Var));
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AppBrandPreRenderColdStartService.RemoteLoader-" + this.f73154f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.dd.run():void");
    }
}
