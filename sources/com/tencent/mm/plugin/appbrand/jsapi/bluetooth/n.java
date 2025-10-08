package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class n implements s {

    /* renamed from: f, reason: collision with root package name */
    public static final m f75582f = new m(null);

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f75583d;

    /* renamed from: e, reason: collision with root package name */
    public final String f75584e;

    public n(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f75583d = runtime;
        this.f75584e = "DefaultBluetoothBackgroundSupportClient#" + i.f75570b.d(runtime);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void c7(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void e4(r listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public boolean k3() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public String m3() {
        return this.f75584e;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void o() {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void o2() throws j {
        throw new j(f51.f.f225951f, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void p3(r listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
    }
}
