package x61;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;

/* loaded from: classes8.dex */
public class e0 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
        }
        switch (action) {
            case "android.net.wifi.WIFI_STATE_CHANGED":
                int intExtra = intent.getIntExtra("wifi_state", 4);
                if (intExtra != 3) {
                    if (intExtra == 1) {
                        f0.f420934m.set(false);
                        break;
                    }
                } else {
                    f0.f420934m.set(true);
                    break;
                }
                break;
            case "android.location.PROVIDERS_CHANGED":
                LocationManager locationManager = (LocationManager) context.getSystemService(oa.b.LOCATION);
                f0.f420935n.set(locationManager.isProviderEnabled("gps"));
                f0.f420936o.set(locationManager.isProviderEnabled("network"));
                break;
            case "android.app.action.APP_BLOCK_STATE_CHANGED":
                f0.f420937p.set(!intent.getBooleanExtra("android.app.extra.BLOCKED_STATE", true));
                break;
        }
    }
}
