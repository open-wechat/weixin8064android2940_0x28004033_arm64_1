package com.tencent.mm.plugin.appbrand;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import java.util.Objects;

/* loaded from: classes8.dex */
public class re implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f82688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k91.b f82689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f82690f;

    public re(k6 k6Var, k91.b bVar, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f82688d = k6Var;
        this.f82689e = bVar;
        this.f82690f = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeRestartHelper", "performRestart OnUiThread appId[%s]", this.f82688d.f70470m);
        try {
            Bitmap bitmapA = qe.a(this.f82688d);
            k6 k6Var = this.f82688d;
            ThreadLocal threadLocal = com.tencent.mm.plugin.appbrand.ui.r5.f84754a;
            if (k6Var != null && bitmapA != null && !bitmapA.isRecycled()) {
                com.tencent.mm.plugin.appbrand.ui.r5.f84755b.put(k6Var, bitmapA);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RuntimeRestartHelper", "performRestart  takeSnapshot appId[%s], e[%s]", this.f82688d.f70470m, e16);
        }
        Objects.requireNonNull(this.f82689e);
        this.f82690f.R1 = this.f82688d.H1();
        if (this.f82688d.a0() == null || ym5.l.c(this.f82688d.a0().f28806v, this.f82690f.f28806v)) {
            this.f82690f.h();
        }
        this.f82690f.Q1 = new AppBrandRuntimeReloadReportBundle(this.f82688d.a0().f72862a2.f83042d, this.f82689e.h());
        this.f82688d.X0(this.f82690f, this.f82689e.h());
    }
}
