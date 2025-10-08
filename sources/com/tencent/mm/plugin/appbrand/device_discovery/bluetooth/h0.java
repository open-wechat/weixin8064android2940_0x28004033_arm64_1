package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f73459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f73460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73461f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f73462g;

    public h0(j11.w0 w0Var, String str, MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo, z zVar) {
        this.f73459d = w0Var;
        this.f73460e = str;
        this.f73461f = monitoredBluetoothDeviceInfo;
        this.f73462g = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.headless.j jVar = com.tencent.mm.plugin.appbrand.headless.j.f73874a;
        g0 g0Var = new g0(this.f73460e, this.f73461f, this.f73462g);
        j11.w0 bundle = this.f73459d;
        kotlin.jvm.internal.o.g(bundle, "bundle");
        try {
            String str = "HeadlessStart[" + bundle.f275952b + "][" + bundle.f275954c + "][" + bundle.f275964h + ']';
            jVar.c(bundle, new com.tencent.mm.plugin.appbrand.headless.f(jVar.b(str), g0Var, str));
        } catch (Throwable th6) {
            m2.n("MicroMsg.AppBrandHeadlessStartService", th6, "headless start failed ", new Object[0]);
            g0Var.a(-11, th6.getMessage());
        }
    }
}
