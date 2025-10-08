package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

/* loaded from: classes8.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f75575d = new j0();

    public j0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WCBluetoothBackgroundApp app = (WCBluetoothBackgroundApp) obj;
        kotlin.jvm.internal.o.g(app, "app");
        return Boolean.valueOf(com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().c(app.f75540d, app.f75541e) == null);
    }
}
