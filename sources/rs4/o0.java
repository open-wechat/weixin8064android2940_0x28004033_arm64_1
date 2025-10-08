package rs4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y9;

/* loaded from: classes9.dex */
public abstract class o0 {
    public static void a() {
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4);
        r4Var.getClass();
        r4Var.clear();
        m2.j("MicroMsg.UpdateUtil", "clearUpdateConfigPrefs", null);
    }

    public static String b() {
        return ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4)).getString("update_downloaded_pack_md5_key", null);
    }

    public static String[] c() {
        String string = ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4)).getString("update_downloaded_ignored_pack", null);
        if (x8.K0(string)) {
            return null;
        }
        return string.split(":");
    }

    public static void d() {
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4);
        r4Var.getClass();
        r4Var.putLong("update_downloading_in_silence", System.currentTimeMillis()).putBoolean("update_download_start_one_immediate", false).commit();
        m2.j("MicroMsg.UpdateUtil", "putDowningInSilence", null);
    }

    public static void e(String str, String str2, String str3, int i16, int i17, int i18, String str4) {
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4);
        r4Var.getClass();
        r4Var.putString("update_downloaded_pack_md5_key", str).putString("update_downloaded_pack_sig_key", str2).putString("update_downloaded_pack_desc_key", str3).putInt("update_downloaded_pack_size_key", i16).putInt("update_downloaded_pack_download_mode", i17).putInt("update_downloaded_pack_update_type", i18).putString("update_download_not_auto_download_range", str4).commit();
        m2.j("MicroMsg.UpdateUtil", "summerupdate putDownloadedPackInfo md5: %s size: %s range: %s", str, Integer.valueOf(i16), str4);
    }

    public static void f() {
        StringBuffer stringBuffer;
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4);
        int i16 = r4Var.getInt("update_downloaded_cancel_times", 0);
        m2.j("MicroMsg.UpdateUtil", "putIgnoreDownloadedPack times %s", Integer.valueOf(i16));
        if (i16 < 2) {
            ((r4) r4Var.putLong("update_downloaded_cancel_ts", System.currentTimeMillis())).putInt("update_downloaded_cancel_times", i16 + 1).commit();
            return;
        }
        String strB = b();
        if (x8.K0(strB)) {
            stringBuffer = null;
        } else {
            String[] strArrC = c();
            stringBuffer = new StringBuffer();
            stringBuffer.append(strB);
            if (strArrC != null) {
                for (String str : strArrC) {
                    if (!x8.K0(str)) {
                        stringBuffer.append(":");
                        stringBuffer.append(str);
                    }
                }
            }
        }
        r4Var.clear();
        if (stringBuffer != null) {
            r4Var.putString("update_downloaded_ignored_pack", stringBuffer.toString());
        }
    }

    public static void g() {
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4);
        r4Var.getClass();
        r4Var.remove("update_downloading_in_silence");
        m2.j("MicroMsg.UpdateUtil", "removeUnfinishDownloadingInSilence", null);
    }

    public static void h(Context context, int i16, int i17) {
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.sandbox.updater.intent.ACTION_UPDATE");
        intent.putExtra("intent_extra_is_silence_stat", true);
        intent.putExtra("intent_extra_opcode", i16);
        if (i16 == 2) {
            intent.putExtra("intent_extra_install_dialog_times", i17);
        }
        intent.setPackage(a3.f181961b);
        context.sendBroadcast(intent, y9.a());
    }

    public static void i(Context context, int i16) {
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.sandbox.updater.intent.ACTION_UPDATE");
        intent.putExtra("intent_extra_is_silence_stat", false);
        intent.putExtra("intent_extra_opcode", i16);
        intent.setPackage(a3.f181961b);
        context.sendBroadcast(intent, y9.a());
    }
}
