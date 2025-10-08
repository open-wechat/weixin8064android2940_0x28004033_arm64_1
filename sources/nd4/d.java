package nd4;

import android.content.IntentFilter;
import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static c f310398a;

    public static boolean a() {
        PowerManager powerManager = (PowerManager) a3.f181960a.getSystemService("power");
        if (powerManager != null) {
            return powerManager.isPowerSaveMode();
        }
        return false;
    }

    public static void b() {
        if (f310398a == null) {
            f310398a = new c(null);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        a3.f181960a.registerReceiver(f310398a, intentFilter);
    }
}
