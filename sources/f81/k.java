package f81;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class k extends BroadcastReceiver {
    public k(j jVar) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m2.j("MicroMsg.WiFiManagerWrapper", "onReceive", null);
        if (intent == null || !"android.net.wifi.SCAN_RESULTS".equals(intent.getAction())) {
            m2.s("MicroMsg.WiFiManagerWrapper", "onReceive, action not match", null);
            return;
        }
        g gVar = l.f227200g;
        if (gVar == null) {
            m2.j("MicroMsg.WiFiManagerWrapper", "onReceive, getWiFiListCallback is null", null);
        } else {
            ((e81.h) gVar).a(l.a(false));
        }
    }
}
