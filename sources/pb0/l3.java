package pb0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.provider.Settings;
import android.view.Display;
import java.util.Iterator;

@cv4.b(dependencies = {j2.class})
/* loaded from: classes10.dex */
public final class l3 extends bv4.w implements qb0.e0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f326291d = "MicroMsg.WalletSecurityUtilService";

    /* renamed from: e, reason: collision with root package name */
    public final int f326292e = 255;

    public boolean aa() {
        kotlin.jvm.internal.b bVar;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object systemService = context != null ? context.getSystemService("display") : null;
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        Display[] displays = displayManager != null ? displayManager.getDisplays() : null;
        if (displays == null) {
            return false;
        }
        Iterator itA = kotlin.jvm.internal.c.a(displays);
        do {
            bVar = (kotlin.jvm.internal.b) itA;
            if (!bVar.hasNext()) {
                return false;
            }
        } while ((((Display) bVar.next()).getFlags() & 8) == 0);
        return true;
    }

    public boolean da() {
        Network[] allNetworks;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object systemService = context != null ? context.getSystemService("connectivity") : null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        ConnectivityManager connectivityManager2 = connectivityManager != null ? connectivityManager : null;
        if (connectivityManager2 == null || (allNetworks = connectivityManager2.getAllNetworks()) == null) {
            return false;
        }
        Iterator itA = kotlin.jvm.internal.c.a(allNetworks);
        while (true) {
            kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
            if (!bVar.hasNext()) {
                return false;
            }
            NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities((Network) bVar.next());
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                return true;
            }
        }
    }

    public boolean fa() {
        lb0.n nVar = (lb0.n) bv4.n0.c(lb0.n.class);
        return nVar != null && ((kb0.r) nVar).da();
    }

    public float ga() throws Settings.SettingNotFoundException {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (context == null) {
            return 0.0f;
        }
        try {
            int i16 = Settings.System.getInt(context.getContentResolver(), "screen_brightness");
            if (i16 < 0) {
                i16 = 0;
            }
            int i17 = this.f326292e;
            if (i16 > i17) {
                i16 = i17;
            }
            return i16 / 255.0f;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f326291d, "Failed to get system screen brightness %s", e16.getLocalizedMessage());
            return 0.0f;
        }
    }
}
