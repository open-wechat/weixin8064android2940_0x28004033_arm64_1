package d14;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import org.json.JSONObject;
import rg0.j1;
import rj.k;
import vn.w0;
import xc3.r;

/* loaded from: classes4.dex */
public abstract class c {
    public static String a(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("buildAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strTrim = str.trim();
        if (TextUtils.isEmpty(strTrim) || TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("buildAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return "";
        }
        try {
            String strG = k.g((strTrim.toLowerCase() + "_" + str2).getBytes(rv.f32703b));
            if (!TextUtils.isEmpty(strG)) {
                String str3 = "waid" + strG;
                SnsMethodCalculate.markEndTimeMs("buildAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
                return str3;
            }
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "getAppWaid, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("buildAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        return "";
    }

    public static synchronized String b(String str) {
        String strA;
        SnsMethodCalculate.markStartTimeMs("doGetAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            strA = a(str, g());
            m2.j("ad.waid.WaidHelper", "doGetAppWaid pkg=" + str + ", appWaid=" + strA + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            SnsMethodCalculate.markEndTimeMs("doGetAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "doGetAppWaid exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("doGetAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return "";
        }
        return strA;
    }

    public static String c() {
        SnsMethodCalculate.markStartTimeMs("dumpKV", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        JSONObject jSONObject = new JSONObject();
        try {
            r4 r4VarH = r4.H("ad_id_kv_pref");
            String[] strArrB = r4VarH.b();
            if (strArrB != null && strArrB.length > 0) {
                for (String str : strArrB) {
                    jSONObject.put(str, r4VarH.getString(str, ""));
                }
            }
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "dumpKV exp=" + th6.toString(), null);
        }
        String string = jSONObject.toString();
        SnsMethodCalculate.markEndTimeMs("dumpKV", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        return string;
    }

    public static String d(String str) {
        SnsMethodCalculate.markStartTimeMs("getAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return "";
        }
        SnsMethodCalculate.markStartTimeMs("isInnerExptWaidEnable", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        try {
            z = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_waid_inner_switch, 1) > 0;
            SnsMethodCalculate.markEndTimeMs("isInnerExptWaidEnable", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "isInnerExptWaidEnable, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isInnerExptWaidEnable", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        }
        if (z) {
            String strB = b(str);
            SnsMethodCalculate.markEndTimeMs("getAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return strB;
        }
        m2.s("ad.waid.WaidHelper", "getAppWaid, isInnerExptWaidEnable==false", null);
        SnsMethodCalculate.markEndTimeMs("getAppWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        return "";
    }

    public static String e() {
        SnsMethodCalculate.markStartTimeMs("getAppWaidKey", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        StringBuilder sb6 = new StringBuilder("appWaid_");
        String str = Build.BRAND;
        SnsMethodCalculate.markStartTimeMs("formatStr", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strReplace = str.replace(" ", "_");
        SnsMethodCalculate.markEndTimeMs("formatStr", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        sb6.append(strReplace);
        sb6.append("_");
        String strM = w0.m();
        SnsMethodCalculate.markStartTimeMs("formatStr", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        String strReplace2 = strM.replace(" ", "_");
        SnsMethodCalculate.markEndTimeMs("formatStr", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        sb6.append(strReplace2);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("getAppWaidKey", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        return string;
    }

    public static int f() {
        SnsMethodCalculate.markStartTimeMs("getKVCount", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        int length = 0;
        try {
            String[] strArrB = r4.H("ad_id_kv_pref").b();
            if (strArrB != null) {
                length = strArrB.length;
            }
            SnsMethodCalculate.markEndTimeMs("getKVCount", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return length;
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "getKVCount exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getKVCount", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return 0;
        }
    }

    public static String g() {
        SnsMethodCalculate.markStartTimeMs("getRawWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        try {
            String strE = e();
            SnsMethodCalculate.markStartTimeMs("getKVString", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            String string = r4.H("ad_id_kv_pref").getString(strE, "");
            SnsMethodCalculate.markEndTimeMs("getKVString", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            String strRb = r.INSTANCE.rb();
            m2.j("ad.waid.WaidHelper", "getRawWaid, key=" + strE + ", wxWaid=" + strRb + ", localWaid=" + string, null);
            int i16 = 1;
            if (TextUtils.isEmpty(string) && !TextUtils.isEmpty(strRb)) {
                k(strE, strRb);
                String strC = c();
                int iF = f();
                m2.s("ad.waid.WaidHelper", "device changed, update localWaid, key=" + strE + ", kvCount=" + iF, null);
                if (iF > 1) {
                    f.b(strC);
                }
                string = strRb;
            }
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(strRb) && !string.equals(strRb)) {
                boolean zI = i();
                m2.j("ad.waid.WaidHelper", "waid Changed, key=" + strE + ", localWaid=" + string + ", wxWaid=" + strRb + ", isNeedUpdate=" + zI, null);
                if (zI) {
                    k(strE, strRb);
                    string = strRb;
                }
                int iF2 = f();
                if (!zI) {
                    i16 = 0;
                }
                f.e(string, strRb, i16, iF2);
            }
            SnsMethodCalculate.markEndTimeMs("getRawWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return string;
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "getRawWaid exp=" + Log.getStackTraceString(th6), null);
            SnsMethodCalculate.markEndTimeMs("getRawWaid", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return "";
        }
    }

    public static boolean h() {
        SnsMethodCalculate.markStartTimeMs("isExptWaidEnable", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        try {
            boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_waid_switch, 0) > 0;
            SnsMethodCalculate.markEndTimeMs("isExptWaidEnable", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "isExptWaidEnable, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isExptWaidEnable", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return false;
        }
    }

    public static boolean i() {
        SnsMethodCalculate.markStartTimeMs("isExptWaidNeedUpdate", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        try {
            boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_waid_update_switch, 0) > 0;
            SnsMethodCalculate.markEndTimeMs("isExptWaidNeedUpdate", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("ad.waid.WaidHelper", "isExptWaidNeedUpdate, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isExptWaidNeedUpdate", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return false;
        }
    }

    public static boolean j() {
        SnsMethodCalculate.markStartTimeMs("isWxEnvInitDone", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        boolean z16 = j1.i().f345523k && j1.b().m();
        SnsMethodCalculate.markEndTimeMs("isWxEnvInitDone", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        return z16;
    }

    public static void k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("saveKVString", "com.tencent.mm.plugin.sns.waid.WaidHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("saveKVString", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            return;
        }
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        r4 r4VarH = r4.H("ad_id_kv_pref");
        int iF = f();
        if (iF >= 10) {
            r4VarH.clear();
            m2.e("ad.waid.WaidHelper", "saveKVString, clearKv, kvCOunt=" + iF, null);
        }
        r4VarH.getClass();
        r4VarH.putString(str, str2).commit();
        SnsMethodCalculate.markEndTimeMs("saveKVString", "com.tencent.mm.plugin.sns.waid.WaidHelper");
    }
}
