package ty1;

import android.content.SharedPreferences;
import android.os.Build;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.Map;
import rg0.m;

/* loaded from: classes6.dex */
public class e implements c {
    @Override // ty1.c
    public void a() {
        Map mapC;
        SharedPreferences sharedPreferencesW = m.w();
        sharedPreferencesW.edit().putBoolean("keepaliveserviceswitch", false).commit();
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_specialscenesetingsswitch, -1);
        m2.j("MicroMsg.NotificationSpecialSingleton", "iniNotificationSpecialSceneSwitchEnable() enable:%s", Integer.valueOf(iSa));
        if (!(iSa == 1)) {
            if (iSa == 0) {
                b(sharedPreferencesW, false);
                return;
            }
            if (iSa == 2) {
                b(sharedPreferencesW, true);
                return;
            }
            return;
        }
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_specialscenesetingsswitchdetail, "", true);
        m2.j("MicroMsg.NotificationSpecialSingleton", "specialSceneDetail %s", strFa);
        if (!x8.K0(strFa) && (mapC = da.c(strFa, "manufacturerlist", null)) != null) {
            int iO = mapC.containsKey(".manufacturerlist.size") ? x8.O((String) mapC.get(".manufacturerlist.size"), 0) : 0;
            int i16 = Build.VERSION.SDK_INT;
            int i17 = 0;
            while (true) {
                if (i17 >= iO) {
                    break;
                }
                if (i17 == 0) {
                    String str = (String) mapC.get(".manufacturerlist.manufacturer.name");
                    if (str == null) {
                        str = "";
                    }
                    if (str.equalsIgnoreCase(Build.MANUFACTURER)) {
                        String str2 = (String) mapC.get(".manufacturerlist.manufacturer.sdkversionmin");
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = (String) mapC.get(".manufacturerlist.manufacturer.sdkversionmax");
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) mapC.get(".manufacturerlist.manufacturer.versintime");
                        zB = qt4.d.b(i16, str2, str3, str4 != null ? str4 : "");
                    } else {
                        i17++;
                    }
                } else {
                    String str5 = (String) mapC.get(".manufacturerlist.manufacturer" + i17 + ".name");
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (str5.equalsIgnoreCase(Build.MANUFACTURER)) {
                        String str6 = (String) mapC.get(".manufacturerlist.manufacturer" + i17 + ".sdkversionmin");
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str7 = (String) mapC.get(".manufacturerlist.manufacturer" + i17 + ".sdkversionmax");
                        if (str7 == null) {
                            str7 = "";
                        }
                        String str8 = (String) mapC.get(".manufacturerlist.manufacturer" + i17 + ".versintime");
                        zB = qt4.d.b(i16, str6, str7, str8 != null ? str8 : "");
                    } else {
                        i17++;
                    }
                }
            }
        }
        b(sharedPreferencesW, zB);
    }

    public final void b(SharedPreferences sharedPreferences, boolean z16) {
        sharedPreferences.edit().putInt("special_scene_enable", z16 ? 1 : 0).commit();
        m2.j("MicroMsg.NotificationSpecialSingleton", "setSpecialSceneEnable() enable: %s", Boolean.valueOf(z16));
    }
}
