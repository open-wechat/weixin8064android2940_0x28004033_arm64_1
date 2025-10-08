package az1;

import com.tencent.mm.autogen.events.ExtGetWifiListEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.j8;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExtGetWifiListEvent f10456d;

    public c(d dVar, ExtGetWifiListEvent extGetWifiListEvent) {
        this.f10456d = extGetWifiListEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        j8 j8Var;
        m2.j("MicroMsg.ExtControlProviderOpenApi", "getWifiList run", null);
        ExtGetWifiListEvent extGetWifiListEvent = this.f10456d;
        if (extGetWifiListEvent == null || (j8Var = extGetWifiListEvent.f51547h) == null) {
            return;
        }
        j8Var.getClass();
    }
}
