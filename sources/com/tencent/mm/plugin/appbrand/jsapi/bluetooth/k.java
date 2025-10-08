package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class k implements d, k41.k {

    /* renamed from: a */
    public final AppBrandRuntime f75576a;

    /* renamed from: b */
    public final String f75577b;

    /* renamed from: c */
    public volatile boolean f75578c;

    public k(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f75576a = runtime;
        this.f75577b = "MicroMsg.AppBrand.BluetoothConnectStateChangeListener#" + i.f75570b.d(runtime);
    }

    @Override // k41.k
    public void a(String str, boolean z16) {
        m2.j(this.f75577b, "onBleConnectionStateChange, deviceId: " + str + ", connected: " + z16, null);
        if (str == null) {
            return;
        }
        b(str, z16);
    }

    public abstract void b(String str, boolean z16);
}
