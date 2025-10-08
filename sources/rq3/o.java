package rq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class o {

    /* renamed from: a */
    public static final HashMap f348634a = new HashMap();

    /* renamed from: b */
    public static final HashMap f348635b = new HashMap();

    public static void a(String str) {
        long jCurrentTimeMillis;
        HashMap map;
        Boolean bool;
        SnsMethodCalculate.markStartTimeMs("checkInit", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            map = f348635b;
            bool = (Boolean) map.get(str);
        } catch (Throwable th6) {
            m2.e("SnsAdLocalStoreage", "checkInit, exp=" + th6.toString(), null);
        }
        if (map.containsKey(str) && bool != null && bool.booleanValue()) {
            SnsMethodCalculate.markEndTimeMs("checkInit", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
            return;
        }
        HashMap map2 = new HashMap();
        try {
            String string = r4.H("sns_ad_mmkv").getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    if (!TextUtils.isEmpty(next)) {
                        map2.put(next, strOptString);
                    }
                }
            }
            m2.j("SnsAdLocalStoreage", "checkInit, snsId=" + str + ", value=" + string + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Throwable th7) {
            m2.e("SnsAdLocalStoreage", "checkInit exp=" + th7.toString(), null);
        }
        f348634a.put(str, map2);
        map.put(str, Boolean.TRUE);
        SnsMethodCalculate.markEndTimeMs("checkInit", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
    }

    public static void b() {
        SnsMethodCalculate.markStartTimeMs("clearCache", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        m2.j("SnsAdLocalStoreage", "clearCache", null);
        HashMap map = f348634a;
        synchronized (map) {
            try {
                map.clear();
                f348635b.clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("clearCache", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("clearCache", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
    }

    public static String c(String str) {
        SnsMethodCalculate.markStartTimeMs("getAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        String strD = d("", str);
        SnsMethodCalculate.markEndTimeMs("getAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        return strD;
    }

    public static String d(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        try {
        } catch (Throwable th6) {
            m2.e("SnsAdLocalStoreage", "getAdValue, exp=" + th6.toString(), null);
        }
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (TextUtils.isEmpty(str)) {
            str = "default_snsid_123456";
        }
        HashMap map = f348634a;
        synchronized (map) {
            try {
                a(str);
                HashMap map2 = (HashMap) map.get(str);
                if (map2 == null) {
                    SnsMethodCalculate.markEndTimeMs("getAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
                    return "";
                }
                String str3 = (String) map2.get(str2);
                boolean z16 = x8.f182599a;
                if (str3 == null) {
                    str3 = "";
                }
                SnsMethodCalculate.markEndTimeMs("getAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
                return str3;
            } finally {
                SnsMethodCalculate.markEndTimeMs("getAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
            }
        }
    }

    public static String e(String str) {
        SnsMethodCalculate.markStartTimeMs("getAdValueMultiprocess", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        String strC = a3.q() ? c(str) : AdLandingPagesProxy.getInstance().getAdValue("", str);
        SnsMethodCalculate.markEndTimeMs("getAdValueMultiprocess", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        return strC;
    }

    public static void f(String str) {
        SnsMethodCalculate.markStartTimeMs("saveAdKV", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = (HashMap) f348634a.get(str);
            SnsMethodCalculate.markStartTimeMs("mapToJsonStr", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
            String string = "{}";
            if (map == null || map.size() == 0) {
                SnsMethodCalculate.markEndTimeMs("mapToJsonStr", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
            } else {
                try {
                    string = new JSONObject(map).toString();
                    SnsMethodCalculate.markEndTimeMs("mapToJsonStr", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
                } catch (Throwable unused) {
                    SnsMethodCalculate.markEndTimeMs("mapToJsonStr", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
                }
            }
            r4 r4VarH = r4.H("sns_ad_mmkv");
            r4VarH.getClass();
            r4VarH.putString(str, string).apply();
            m2.j("SnsAdLocalStoreage", "saveAdKV, snsId=" + str + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", value=" + string, null);
        } catch (Throwable th6) {
            m2.e("SnsAdLocalStoreage", "saveAdKV, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("saveAdKV", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
    }

    public static void g(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("setAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        h("", str, str2);
        SnsMethodCalculate.markEndTimeMs("setAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
    }

    public static void h(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("setAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        try {
        } catch (Throwable th6) {
            m2.e("SnsAdLocalStoreage", "setAdValue, exp=" + th6.toString(), null);
        }
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("setAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "default_snsid_123456";
        }
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        HashMap map = f348634a;
        synchronized (map) {
            try {
                a(str);
                HashMap map2 = (HashMap) map.get(str);
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(str2, str3);
                f(str);
            } finally {
                SnsMethodCalculate.markEndTimeMs("setAdValue", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
            }
        }
    }

    public static void i(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("setAdValueMultiprocess", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
        if (a3.q()) {
            g(str, str2);
        } else {
            AdLandingPagesProxy.getInstance().setAdValue("", str, str2);
        }
        SnsMethodCalculate.markEndTimeMs("setAdValueMultiprocess", "com.tencent.mm.plugin.sns.ad.SnsAdLocalStoreage");
    }
}
