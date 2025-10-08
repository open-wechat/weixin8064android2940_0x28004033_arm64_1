package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;

/* loaded from: classes8.dex */
public final class q0 extends com.tencent.mm.plugin.appbrand.report.model.h implements com.tencent.mm.plugin.appbrand.report.model.r {

    /* renamed from: h */
    public volatile long f83036h;

    /* renamed from: i */
    public volatile boolean f83037i;

    /* renamed from: j */
    public volatile String f83038j;

    /* renamed from: k */
    public volatile AppBrandRuntime f83039k;

    public q0(int i16) {
        super(i16);
        this.f83036h = 0L;
        this.f83037i = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.h
    public void d() {
        super.d();
        if (AppBrandRuntimeWCAccessible.isGame(this.f83039k)) {
            String strX = this.f83039k.Z ? this.f83039k.X() : this.f83039k.d0().getCurrentUrl();
            this.f83036h = 0L;
            if (strX.startsWith("__wx__")) {
                this.f83037i = false;
                this.f83038j = null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.h
    public void e(AppBrandRuntime appBrandRuntime) {
        this.f82889c = appBrandRuntime.f70470m;
        this.f82890d = appBrandRuntime;
        this.f83039k = appBrandRuntime;
    }
}
