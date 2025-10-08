package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Base64;
import com.tencent.mm.ui.oj;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.WebView;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class z8 extends c9 {

    /* renamed from: a */
    public static com.tencent.mm.sdk.platformtools.m6 f181549a;

    /* renamed from: b */
    public static final Pattern f181550b = Pattern.compile("data:(image|img)/\\S+;base64,\\S+");

    /* renamed from: c */
    public static int f181551c = -1;

    /* renamed from: d */
    public static int f181552d = -1;

    public static String b(Context context, String str) {
        return zc1.o0.a(context, str, (zc1.n0) uc.f.a(zc1.n0.class));
    }

    public static final String c(Map map) {
        StringBuilder sb6 = new StringBuilder();
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && obj != null && (!(obj instanceof String) || !com.tencent.mm.sdk.platformtools.x8.K0((String) obj))) {
                    if (sb6.length() > 0) {
                        sb6.append("&");
                    }
                    sb6.append(str);
                    sb6.append("=");
                    sb6.append(obj);
                }
            }
        }
        return sb6.toString();
    }

    public static final String d(String str, int i16) throws UnsupportedEncodingException {
        byte[] bytes;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return str;
        }
        try {
            bytes = str.getBytes(ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException e16) {
            bytes = str.getBytes();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "getBytes fail, throw : %s", e16.getMessage());
        }
        return Base64.encodeToString(bytes, i16);
    }

    public static String e(String str) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return oj.C() ? jSONObject.optString("dark") : jSONObject.optString("light");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", e16.getMessage(), null);
            }
        }
        return null;
    }

    public static void f(Context context, String str, String str2, String str3, boolean z16, b9 b9Var) {
        if (f181549a == null) {
            f181549a = new com.tencent.mm.sdk.platformtools.m6(1, "webview-save-image", 1);
        }
        f181549a.a(new y8(context, str, str2, str3, z16, 1, b9Var, null));
    }

    public static void g(Context context, String str, String str2, String str3, boolean z16, b9 b9Var, a9 a9Var) {
        if (f181549a == null) {
            f181549a = new com.tencent.mm.sdk.platformtools.m6(1, "webview-save-image", 1);
        }
        f181549a.a(new y8(context, str, str2, str3, z16, 1, b9Var, a9Var));
    }

    public static void h(Context context, String str, String str2, boolean z16, b9 b9Var) {
        g(context, str, "", str2, z16, b9Var, null);
    }

    public static void i(WebView webView, String str, String str2, boolean z16) {
        if (webView == null) {
            return;
        }
        s8 s8Var = new s8(webView);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUtil", "getJsResult fail, invalid argument, scheme = %s, jsCode = %s", str, str2);
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new r8(s8Var));
            com.tencent.mm.sdk.platformtools.x3.h(new t8(z16, s8Var, str, str2));
        }
    }

    public static String j() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "no";
        }
        if (activeNetworkInfo.getType() == 1) {
            return "WIFI";
        }
        activeNetworkInfo.getExtraInfo();
        activeNetworkInfo.getType();
        activeNetworkInfo.getExtraInfo();
        return activeNetworkInfo.getExtraInfo() != null ? activeNetworkInfo.getExtraInfo().toLowerCase() : "no";
    }

    public static String k(String str) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && f181550b.matcher(str).matches()) {
            return str.substring(str.indexOf("base64,") + 7).trim();
        }
        return null;
    }

    public static boolean l() {
        int i16 = f181552d;
        if (i16 != -1) {
            return i16 == 1;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a() && 1 > com.tencent.mm.sdk.platformtools.m2.g()) {
            return true;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_mp_video_share_to_sns, 0);
        f181552d = iSa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUtil", "mpVideoShareToSns open=%d", Integer.valueOf(iSa));
        return f181552d == 1;
    }

    public static void m(Context context, String str, String str2, String str3, boolean z16, a9 a9Var) {
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(context, new o8(context, str, str2, str3, z16, a9Var), new p8(context));
    }

    public static boolean n() {
        int i16 = f181551c;
        if (i16 != -1) {
            return i16 == 1;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_pagecommit_update_random_str_v2, 1);
        f181551c = iSa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUtil", "updateRandomStr updateRandomStr=%d", Integer.valueOf(iSa));
        return f181551c == 1;
    }
}
