package com.tencent.mm.modelimage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class o2 {

    /* renamed from: a */
    public static String[] f67023a;

    public static String a(int i16) {
        return String.format("System=android-%d,ClientVersion=%d,NetworkType=%d,Scene=%d", Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i16), Integer.valueOf(c()), 1);
    }

    public static String b(int i16) {
        return String.format("System=android-%d,ClientVersion=%d,NetworkType=%d,Scene=%d", Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i16), Integer.valueOf(c()), 2);
    }

    public static int c() {
        Context context = a3.f181960a;
        if (w4.y(context)) {
            return 1;
        }
        if (w4.r(context)) {
            return 5;
        }
        if (w4.q(context)) {
            return 4;
        }
        if (w4.p(context)) {
            return 3;
        }
        return w4.o(context) ? 2 : 0;
    }

    public static String d(String str) {
        if (!g()) {
            return str;
        }
        String[] strArr = f67023a;
        if (strArr == null || strArr.length == 0) {
            e();
        }
        if (!f(str)) {
            return str;
        }
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("wxtype");
            if (x8.K0(queryParameter)) {
                return str;
            }
            String lowerCase = queryParameter.toLowerCase();
            if (!lowerCase.equals("gif") && !lowerCase.contains("gif")) {
                String queryParameter2 = uri.getQueryParameter("tp");
                return ((x8.K0(queryParameter2) || !queryParameter2.equals("webp")) && !x8.K0(lowerCase)) ? uri.buildUpon().appendQueryParameter("tp", "webp").build().toString() : str;
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static void e() {
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BizEnableWebpUrl");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebpUtil", "initCdnUrlList, urllist: %s", strD);
            if (x8.K0(strD)) {
                return;
            }
            String[] strArrSplit = strD.split(";");
            f67023a = strArrSplit;
            int length = strArrSplit.length;
        } catch (nt0.c unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebpUtil", "initCdnUrlList fail, AccountNotReady", null);
        } catch (Exception e16) {
            e16.getMessage();
        }
    }

    public static boolean f(String str) {
        String[] strArr = f67023a;
        if (strArr != null && strArr.length > 0 && !x8.K0(str)) {
            for (String str2 : f67023a) {
                if (str.startsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean g() {
        if (f67023a == null) {
            e();
        }
        String[] strArr = f67023a;
        return strArr != null && strArr.length > 0 && vn.v1.f384945m.F == 1;
    }

    public static boolean h(String str) {
        if (x8.K0(str) || !f(str)) {
            return false;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("tp");
        if (!x8.K0(queryParameter)) {
            if (queryParameter.equals("webp")) {
                return true;
            }
        }
        return false;
    }
}
