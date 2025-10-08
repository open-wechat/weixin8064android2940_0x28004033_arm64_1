package vj;

import android.net.Uri;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a */
    public static String[] f382969a;

    /* renamed from: b */
    public static Boolean f382970b;

    /* renamed from: c */
    public static String f382971c;

    public static String a() {
        String str = f382971c;
        if (str != null) {
            return str;
        }
        try {
            f382971c = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BizEnableWxPicUrl");
        } catch (nt0.c unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizImageStrategy", "alvinluo initCdnUrlList fail, AccountNotReady", null);
        } catch (Exception e16) {
            e16.getMessage();
        }
        String str2 = f382971c;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str2 == null ? "" : str2;
    }

    public static String b(String str, int i16, boolean z16) {
        boolean z17 = false;
        if (z16) {
            if (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4) {
                z17 = true;
            }
        }
        return c(str, z17);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x003e A[Catch: Exception -> 0x00c5, TRY_LEAVE, TryCatch #0 {Exception -> 0x00c5, blocks: (B:73:0x0022, B:75:0x002c, B:77:0x0036, B:80:0x003e, B:83:0x004b, B:86:0x0053, B:98:0x007b, B:101:0x008a, B:103:0x0094, B:106:0x009b, B:109:0x00a8, B:112:0x00af, B:114:0x00b5), top: B:118:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(java.lang.String r5, boolean r6) {
        /*
            boolean r0 = f()
            java.lang.String r1 = "wxtype"
            java.lang.String r2 = "gif"
            java.lang.String r3 = "tp"
            if (r0 == 0) goto L64
            if (r6 == 0) goto L64
            java.lang.String[] r6 = vj.c.f382969a
            if (r6 == 0) goto L17
            int r6 = r6.length
            if (r6 != 0) goto L1a
        L17:
            d()
        L1a:
            boolean r6 = e(r5)
            if (r6 != 0) goto L22
            goto Lc5
        L22:
            android.net.Uri r6 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r0 = r6.getQueryParameter(r1)     // Catch: java.lang.Exception -> Lc5
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.toLowerCase()     // Catch: java.lang.Exception -> Lc5
            boolean r1 = r0.equals(r2)     // Catch: java.lang.Exception -> Lc5
            if (r1 != 0) goto Lc5
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Exception -> Lc5
            if (r0 == 0) goto L3e
            goto Lc5
        L3e:
            java.lang.String r0 = r6.getQueryParameter(r3)     // Catch: java.lang.Exception -> Lc5
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r2 = "wxpic"
            if (r1 != 0) goto L53
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Exception -> Lc5
            if (r0 == 0) goto L53
            goto Lc5
        L53:
            android.net.Uri$Builder r6 = r6.buildUpon()     // Catch: java.lang.Exception -> Lc5
            android.net.Uri$Builder r6 = r6.appendQueryParameter(r3, r2)     // Catch: java.lang.Exception -> Lc5
            android.net.Uri r6 = r6.build()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Exception -> Lc5
            goto Lc5
        L64:
            boolean r6 = com.tencent.mm.modelimage.o2.g()
            if (r6 == 0) goto Lc5
            java.lang.String[] r6 = vj.c.f382969a
            if (r6 == 0) goto L71
            int r6 = r6.length
            if (r6 != 0) goto L74
        L71:
            d()
        L74:
            boolean r6 = e(r5)
            if (r6 != 0) goto L7b
            goto Lc5
        L7b:
            android.net.Uri r6 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r0 = r6.getQueryParameter(r1)     // Catch: java.lang.Exception -> Lc5
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Exception -> Lc5
            if (r1 == 0) goto L8a
            goto Lc5
        L8a:
            java.lang.String r0 = r0.toLowerCase()     // Catch: java.lang.Exception -> Lc5
            boolean r1 = r0.equals(r2)     // Catch: java.lang.Exception -> Lc5
            if (r1 != 0) goto Lc5
            boolean r1 = r0.contains(r2)     // Catch: java.lang.Exception -> Lc5
            if (r1 == 0) goto L9b
            goto Lc5
        L9b:
            java.lang.String r1 = r6.getQueryParameter(r3)     // Catch: java.lang.Exception -> Lc5
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r4 = "webp"
            if (r2 != 0) goto Laf
            boolean r1 = r1.equals(r4)     // Catch: java.lang.Exception -> Lc5
            if (r1 == 0) goto Laf
            goto Lc5
        Laf:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Exception -> Lc5
            if (r0 != 0) goto Lc5
            android.net.Uri$Builder r6 = r6.buildUpon()     // Catch: java.lang.Exception -> Lc5
            android.net.Uri$Builder r6 = r6.appendQueryParameter(r3, r4)     // Catch: java.lang.Exception -> Lc5
            android.net.Uri r6 = r6.build()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Exception -> Lc5
        Lc5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vj.c.c(java.lang.String, boolean):java.lang.String");
    }

    public static void d() {
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BizEnableWxPicUrl");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImageStrategy", "alvinluo initCdnUrlList, urlList: %s", strD);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
                return;
            }
            String[] strArrSplit = strD.split(";");
            f382969a = strArrSplit;
            int length = strArrSplit.length;
        } catch (nt0.c unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizImageStrategy", "alvinluo initCdnUrlList fail, AccountNotReady", null);
        } catch (Exception e16) {
            e16.getMessage();
        }
    }

    public static boolean e(String str) {
        String[] strArr = f382969a;
        if (strArr != null && strArr.length > 0 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            for (String str2 : f382969a) {
                if (str.startsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean f() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (f382970b == null) {
            f382970b = Boolean.TRUE;
        }
        return f382970b.booleanValue();
    }

    public static boolean g(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !e(str)) {
            return false;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("tp");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(queryParameter)) {
            if (queryParameter.equals("wxpic")) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !e(str)) {
            return false;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("tp");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(queryParameter)) {
            if (queryParameter.equals("webp")) {
                return true;
            }
        }
        return false;
    }
}
