package g81;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f236685a;

    public b(e eVar) {
        this.f236685a = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        m2.j("MicroMsg.WiFiConnector", "startMonitorWiFiEvent, action: " + action, null);
        boolean zEquals = "android.net.conn.CONNECTIVITY_CHANGE".equals(action);
        e eVar = this.f236685a;
        if (zEquals || "android.net.wifi.STATE_CHANGE".equals(action)) {
            NetworkInfo activeNetworkInfo = eVar.f236695h.getActiveNetworkInfo();
            WifiInfo wifiInfoA = s.a();
            if (activeNetworkInfo != null && wifiInfoA != null && activeNetworkInfo.getType() == 1 && activeNetworkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTED && wifiInfoA.getNetworkId() == eVar.f236692e.networkId) {
                eVar.b(true, "");
                m2.j("MicroMsg.wifi_event", "CONNECTIVITY_ACTION CONNECTED.", null);
                return;
            }
            return;
        }
        if ("android.net.wifi.supplicant.STATE_CHANGE".equals(action)) {
            int intExtra = -1;
            try {
                intExtra = intent.getIntExtra("supplicantError", -1);
            } catch (Exception e16) {
                m2.e("MicroMsg.WiFiConnector", e16.getMessage(), null);
            }
            if (intExtra == 1) {
                m2.e("MicroMsg.WiFiConnector", "ERROR_AUTHENTICATING", null);
                m2.j("MicroMsg.wifi_event", "ERROR_AUTHENTICATING FAIL.", null);
                eVar.b(false, eVar.f236698k ? "wifi config may be expired" : "password error");
            }
        }
    }
}
