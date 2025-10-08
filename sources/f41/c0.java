package f41;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class c0 implements com.tencent.mm.plugin.appbrand.jsapi.bluetooth.o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225804d;

    public c0(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f225804d = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.o
    public void a(com.tencent.mm.plugin.appbrand.jsapi.bluetooth.f newState) {
        kotlin.jvm.internal.o.g(newState, "newState");
        m2.j("MicroMsg.BLE.PeripheralBleServerManager", "onAuthorizeStateChange, newState: " + newState, null);
        if (com.tencent.mm.plugin.appbrand.jsapi.bluetooth.f.f75559d == newState) {
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g.f75565a.b(this.f225804d.getAppId(), this);
            d0 d0Var = d0.f225808a;
            d0.f225812e = true;
            d0.f225808a.a();
            d0.f225811d = null;
            d0.f225812e = false;
        }
    }
}
