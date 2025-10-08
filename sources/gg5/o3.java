package gg5;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.dynamite.ProviderConstants;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class o3 {

    /* renamed from: a */
    public int f247047a;

    /* renamed from: b */
    public String f247048b;

    /* renamed from: c */
    public String f247049c;

    public o3(int i16, String str, String str2) {
        this.f247047a = i16;
        this.f247048b = str;
        this.f247049c = str2;
    }

    public static String a(String str, String str2) {
        return "back_core_" + str2 + "_for_" + str;
    }

    public static int b(Context context) {
        if (context == null) {
            w3.g("XWebCoreInfo", "getInstalledNewestVersionForCurAbi, context is null, return -1");
            return -1;
        }
        XWalkEnvironment.c(context);
        return x3.h("XWALKINFOS").getInt(a(a.b(), ProviderConstants.API_COLNAME_FEATURE_VERSION), -1);
    }

    public static o3 c(String str) {
        o3 o3Var = new o3();
        SharedPreferences sharedPreferencesH = x3.h("XWALKINFOS");
        o3Var.f247049c = str;
        o3Var.f247047a = sharedPreferencesH.getInt(a(str, ProviderConstants.API_COLNAME_FEATURE_VERSION), -1);
        o3Var.f247048b = sharedPreferencesH.getString(a(str, "versionDetail"), "");
        return o3Var;
    }

    public static boolean d(int i16) {
        SharedPreferences sharedPreferencesH = x3.h("xweb_using_core_version");
        if (sharedPreferencesH == null) {
            return false;
        }
        boolean zContains = sharedPreferencesH.contains("using_core_version_" + i16);
        w3.f("XWebCoreInfo", "core version(" + i16 + ") is using:" + zContains);
        return zContains;
    }

    public static boolean e(int i16, String str, String str2) {
        SharedPreferences.Editor editorEdit = x3.h("XWALKINFOS").edit();
        editorEdit.putInt(a(str2, ProviderConstants.API_COLNAME_FEATURE_VERSION), i16);
        editorEdit.putString(a(str2, "versionDetail"), str);
        boolean zCommit = editorEdit.commit();
        if (zCommit && i16 > 0 && !a.b().equalsIgnoreCase(str2)) {
            if ("armeabi-v7a".equalsIgnoreCase(str2)) {
                t0.e(577L, 238L, 1L);
            } else if ("arm64-v8a".equalsIgnoreCase(str2)) {
                t0.e(577L, 239L, 1L);
            }
        }
        w3.a("XWebCoreInfo", "setVersionInfo, version:" + i16 + ", abi:" + str2 + ", detail:" + str);
        return zCommit;
    }

    public String toString() {
        return "XWebCoreInfo{ver=" + this.f247047a + ", verDetail='" + this.f247048b + "', strAbi='" + this.f247049c + "'}";
    }
}
