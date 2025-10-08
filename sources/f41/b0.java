package f41;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 extends v0 {
    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.BLE.PeripheralBleServerManager", "onDestroy: ", null);
        d0 d0Var = d0.f225808a;
        d0.f225812e = true;
        d0.f225808a.a();
        d0.f225810c = null;
        d0.f225812e = false;
    }
}
