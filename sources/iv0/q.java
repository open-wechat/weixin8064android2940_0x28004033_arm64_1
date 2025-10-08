package iv0;

import android.telephony.TelephonyManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.TimeZone;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class q {
    public static boolean a() {
        if (TimeZone.getDefault().getRawOffset() != TimeZone.getTimeZone("GMT+08:00").getRawOffset()) {
            return false;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a3.f181960a.getSystemService("phone");
        if (telephonyManager == null) {
            return true;
        }
        String networkCountryIso = telephonyManager.getNetworkCountryIso();
        return x8.K0(networkCountryIso) || networkCountryIso.equalsIgnoreCase("cn");
    }

    public static boolean b() {
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ShakeMusicGlobalSwitch", 0);
        m2.j("MicroMsg.Music.MusicHelperUtils", "isShakeMusicGlobalUser: %d", Integer.valueOf(iB));
        return iB != 0;
    }

    public static boolean c() {
        return a() || b();
    }
}
