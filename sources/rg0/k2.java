package rg0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public abstract class k2 {
    public static void a(Context context, boolean z16) {
        if (context == null) {
            m2.e("MicroMsg.WeChatAppStatus", "editFullExitStatus context == null", null);
            return;
        }
        r4 r4VarH = r4.H("system_config_prefs");
        r4VarH.getClass();
        r4VarH.putBoolean("settings_fully_exit", z16);
        m2.j("MicroMsg.WeChatAppStatus", "editFullExitStatus to " + z16, null);
    }

    public static void b(Context context, boolean z16) {
        if (context == null) {
            m2.e("MicroMsg.WeChatAppStatus", "editShutDownWxStatus context == null", null);
            return;
        }
        context.getSharedPreferences("system_config_prefs_showdown", 4).edit().putBoolean("shut_down_weixin", z16).commit();
        m2.j("MicroMsg.WeChatAppStatus", "editShutDownWxStatus to " + z16, null);
    }

    public static boolean c(Context context) {
        if (context != null) {
            return r4.H("system_config_prefs").getBoolean("settings_fully_exit", true);
        }
        m2.e("MicroMsg.WeChatAppStatus", "getFullExitStatus context == null", null);
        return false;
    }

    public static boolean d(Context context) {
        if (context != null) {
            return context.getSharedPreferences("system_config_prefs_showdown", 4).getBoolean("shut_down_weixin", false);
        }
        m2.e("MicroMsg.WeChatAppStatus", "getShutDownWxStatus context == null", null);
        return false;
    }
}
