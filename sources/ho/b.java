package ho;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import s3.f1;
import s3.l1;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a */
    public static int f263460a = -1;

    /* renamed from: b */
    public static String f263461b = "";

    /* renamed from: c */
    public static SharedPreferences f263462c;

    /* renamed from: d */
    public static String f263463d;

    /* renamed from: e */
    public static boolean f263464e;

    /* renamed from: f */
    public static boolean f263465f;

    public static boolean a() {
        return s().getBoolean("settings_show_detail", true);
    }

    public static boolean b() {
        boolean z16 = s().getBoolean("settings_sound", true);
        if (!eo.h.c(26)) {
            return z16;
        }
        if (f263460a != 0) {
            SharedPreferences sharedPreferencesS = s();
            return sharedPreferencesS.getBoolean("settings_special_scene_sound", sharedPreferencesS.getBoolean("settings_sound", true));
        }
        boolean zD = d();
        if (z16 != zD) {
            l.l(zD);
        }
        return zD;
    }

    public static boolean c() {
        SharedPreferences sharedPreferencesS = s();
        boolean z16 = sharedPreferencesS.getBoolean("settings_voip_scene_sound", b());
        if (!f263464e) {
            f263464e = true;
            sharedPreferencesS.edit().putBoolean("settings_voip_scene_sound", z16).commit();
        }
        return z16;
    }

    public static boolean d() {
        if (!eo.h.c(26)) {
            int iB = f1.b(new l1(a3.f181960a).f351633b);
            return iB >= 3 || iB == -1000;
        }
        NotificationChannel notificationChannel = ((NotificationManager) a3.f181960a.getSystemService(NotificationManager.class)).getNotificationChannel(j());
        if (notificationChannel == null || notificationChannel.getImportance() >= 3) {
            return notificationChannel == null || notificationChannel.getSound() != null;
        }
        return false;
    }

    public static boolean e() {
        if (!eo.h.c(26)) {
            int iB = f1.b(new l1(a3.f181960a).f351633b);
            return iB >= 3 || iB == -1000;
        }
        NotificationChannel notificationChannel = ((NotificationManager) a3.f181960a.getSystemService(NotificationManager.class)).getNotificationChannel(j());
        if (notificationChannel != null) {
            return notificationChannel.getImportance() >= 3 && notificationChannel.shouldVibrate();
        }
        return true;
    }

    public static boolean f(String str) {
        if (!eo.h.b(28)) {
            return true;
        }
        NotificationChannel notificationChannel = ((NotificationManager) a3.f181960a.getSystemService(NotificationManager.class)).getNotificationChannel(str);
        if (notificationChannel == null || notificationChannel.getImportance() >= 3) {
            return notificationChannel == null || notificationChannel.getSound() != null;
        }
        return false;
    }

    public static boolean g(String str) {
        NotificationChannel notificationChannel;
        if (!eo.h.b(28) || (notificationChannel = ((NotificationManager) a3.f181960a.getSystemService(NotificationManager.class)).getNotificationChannel(str)) == null) {
            return true;
        }
        return notificationChannel.getImportance() >= 3 && notificationChannel.shouldVibrate();
    }

    public static boolean h() {
        boolean z16 = s().getBoolean("settings_shake", true);
        if (!eo.h.c(26)) {
            return z16;
        }
        if (f263460a != 0) {
            SharedPreferences sharedPreferencesS = s();
            return sharedPreferencesS.getBoolean("settings_special_scene_shake", sharedPreferencesS.getBoolean("settings_shake", true));
        }
        boolean zE = e();
        if (zE != z16) {
            l.i(zE);
        }
        return zE;
    }

    public static boolean i() {
        SharedPreferences sharedPreferencesS = s();
        boolean z16 = sharedPreferencesS.getBoolean("settings_voip_scene_shake", h());
        if (!f263465f) {
            f263465f = true;
            sharedPreferencesS.edit().putBoolean("settings_voip_scene_shake", z16).commit();
        }
        return z16;
    }

    public static String j() {
        if (x8.K0(f263461b)) {
            f263461b = rg0.m.w().getString("message_channel_id", "message_channel_new_id");
        }
        return f263461b;
    }

    public static String k(int i16) {
        String str = "";
        if (i16 == 0 || i16 == -1) {
            return "";
        }
        switch (i16) {
            case 1:
                str = "Toys";
                break;
            case 2:
                str = "Cupid";
                break;
            case 3:
                str = "Celestial";
                break;
            case 4:
                str = "Delight";
                break;
            case 5:
                str = "Crystals";
                break;
            case 6:
                str = "Fairy";
                break;
            case 7:
                str = "Elegance";
                break;
        }
        return vj0.b.e() + "newmsgringtone/" + a3.f181960a.getString(R.string.ik9, str);
    }

    public static int l() {
        r4 r4VarH = r4.H("setting_notification");
        if (r4VarH != null) {
            return r4VarH.n("settings.ringtone.wechat", -1);
        }
        return -1;
    }

    public static void m() {
        if (qt4.d.c()) {
            f263460a = 1;
            m2.j("MicroMsg.BaseNotificationConfig", "iniSpecialSceneSwitchEnable() mSpecialSceneSwitchEnable:%s", 1);
            return;
        }
        int i16 = s().getInt("special_scene_enable", -1);
        boolean z16 = x8.f182599a;
        if (i16 == -1) {
            f263460a = 0;
        } else {
            f263460a = i16;
        }
        m2.j("MicroMsg.BaseNotificationConfig", "iniSpecialSceneSwitchEnable() sceneEnable:%s mSpecialSceneSwitchEnable:%s", Integer.valueOf(i16), Integer.valueOf(f263460a));
    }

    public static boolean n(int i16, int i17, Context context) {
        if (o()) {
            return true;
        }
        int i18 = s().getInt("settings_active_begin_time_hour", 8);
        int i19 = s().getInt("settings_active_begin_time_min", 0);
        int i26 = s().getInt("settings_active_end_time_hour", 23);
        int i27 = s().getInt("settings_active_end_time_min", 0);
        if (i18 == i26 && i19 == i27) {
            return false;
        }
        if (i18 == i26 && i19 < i27) {
            return i16 == i18 && i17 > i19 && i17 < i27;
        }
        if (i26 > i18) {
            if (i16 > i18 && i16 < i26) {
                return true;
            }
            if (i16 != i18 || i17 <= i19) {
                return i16 == i26 && i17 < i27;
            }
            return true;
        }
        if (i26 >= i18 && (i18 != i26 || i19 <= i27)) {
            return true;
        }
        if (i16 > i18 && i16 <= 23) {
            return true;
        }
        if (i16 == i18 && i17 > i19) {
            return true;
        }
        if (i16 != i26 || i17 >= i27) {
            return i16 > 0 && i16 < i26;
        }
        return true;
    }

    public static boolean o() {
        if (qy1.d.g().i("clicfg_dnd_mode_switch_new", 0, true, false) == 0) {
            return true;
        }
        return s().getBoolean("settings_active_time_full", true);
    }

    public static boolean p() {
        return s().getBoolean("settings_new_msg_notification", true);
    }

    public static boolean q() {
        return s().getBoolean("settings_new_voip_msg_notification", true);
    }

    public static boolean r() {
        NotificationChannel notificationChannel;
        if (new l1(a3.f181960a).a()) {
            return !eo.h.c(26) || (notificationChannel = ((NotificationManager) a3.f181960a.getSystemService(NotificationManager.class)).getNotificationChannel(j())) == null || notificationChannel.getImportance() >= 1;
        }
        return false;
    }

    public static SharedPreferences s() {
        SharedPreferences sharedPreferences = f263462c;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferencesW = rg0.m.w();
        f263462c = sharedPreferencesW;
        return sharedPreferencesW;
    }
}
