package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class w0 extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f73544a;

    /* renamed from: b, reason: collision with root package name */
    public final String f73545b;

    public w0(k6 k6Var) {
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        String str = appBrandInitConfigWCA0 != null ? appBrandInitConfigWCA0.f28808w : null;
        this.f73544a = str == null ? "" : str;
        AppBrandInitConfigWC appBrandInitConfigWCA02 = k6Var.a0();
        String str2 = appBrandInitConfigWCA02 != null ? appBrandInitConfigWCA02.f28806v : null;
        this.f73545b = str2 != null ? str2 : "";
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.l1, com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.e1
    public String a() {
        return this.f73545b;
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.l1, com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.e1
    public String b() {
        return this.f73544a;
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.l1, com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.e1
    public Integer c() {
        return 0;
    }
}
