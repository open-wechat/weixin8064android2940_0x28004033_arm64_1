package az1;

import com.tencent.mm.autogen.events.ExtConnectWifiEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.d8;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExtConnectWifiEvent f10457d;

    public e(f fVar, ExtConnectWifiEvent extConnectWifiEvent) {
        this.f10457d = extConnectWifiEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        d8 d8Var;
        m2.j("MicroMsg.ExtControlProviderOpenApi", "connectWifi run", null);
        ExtConnectWifiEvent extConnectWifiEvent = this.f10457d;
        if (extConnectWifiEvent == null || (d8Var = extConnectWifiEvent.f51541h) == null) {
            return;
        }
        d8Var.getClass();
    }
}
