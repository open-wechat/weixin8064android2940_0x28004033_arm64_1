package com.tencent.mm.plugin.scanner;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Set;
import v80.y1;

/* loaded from: classes6.dex */
public abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f150651a = a3.f181961b;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f150652b = {"http://" + w9.a(R.string.fyt) + "/g/", "https://" + w9.a(R.string.fyt) + "/g/"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f150653c = {"http://" + w9.a(R.string.fyp) + "/", "https://" + w9.a(R.string.fyp) + "/"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f150654d = {"http://" + w9.a(R.string.fyv) + "/u/", "http://" + w9.a(R.string.fyv) + "/ct/", "https://" + w9.a(R.string.fyv) + "/u/", "https://" + w9.a(R.string.fyv) + "/ct/"};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f150655e = {"http://c.weixin.com/g/", "https://c.weixin.com/g/"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f150656f = {"http://work.weixin.qq.com/m/", "https://work.weixin.qq.com/m/", "http://work.weixin.qq.com/gm/", "https://work.weixin.qq.com/gm/"};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f150657g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f150658h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f150659i;

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f150660j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f150661k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f150662l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f150663m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f150664n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f150665o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f150666p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f150667q;

    static {
        String[] strArr = {"https://wx.tenpay.com/f2f", "wxp://f2f", "https://" + w9.a(R.string.fye) + "/qr/", "https://payapp.wechatpay.cn/qr/", "https://payapp.wechatpay.cn/sjt/qr/", "https://payapp.weixin.qq.com/sjt/qr/"};
        f150657g = strArr;
        f150658h = new String[]{strArr[0], strArr[1], strArr[2], "weixin://wxpay/bizpayurl", "wxp://wbf2f", "weixin://wxpay/bindurl", "wxhb://f2f", strArr[3]};
        f150659i = new String[]{"m", "n"};
        f150660j = new String[]{"https://" + w9.a(R.string.fyt) + "/f/", "http://" + w9.a(R.string.fyt) + "/f/"};
        f150661k = y1.f380192a;
        f150662l = y1.f380193b;
        f150663m = y1.f380194c;
        f150664n = y1.f380195d;
        f150665o = 1;
        f150666p = 2;
        f150667q = 4;
    }

    public static Set a() {
        HashSet hashSet = new HashSet();
        hashSet.add(f150661k);
        hashSet.add(f150662l);
        hashSet.add(f150663m);
        hashSet.add(f150664n);
        if (a3.q()) {
            ho.e eVarA = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a();
            String strB = eVarA != null ? eVarA.b(1, "ScanCode", "brandCodePrefix") : "";
            if (!x8.K0(strB)) {
                String[] strArrSplit = strB.split("\\|");
                for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                    if (!x8.K0(strArrSplit[i16])) {
                        hashSet.add(strArrSplit[i16]);
                    }
                }
            }
        }
        return hashSet;
    }

    public static Set b() {
        HashSet hashSet = new HashSet();
        hashSet.add("k");
        hashSet.add("l");
        if (a3.q()) {
            ho.e eVarA = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a();
            String strB = eVarA != null ? eVarA.b(1, "ScanCode", "weAppCodePrefix") : "";
            if (!x8.K0(strB)) {
                String[] strArrSplit = strB.split("\\|");
                for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                    if (!x8.K0(strArrSplit[i16])) {
                        hashSet.add(strArrSplit[i16]);
                    }
                }
            }
        }
        return hashSet;
    }

    public static boolean c(int i16, String str, boolean z16, boolean z17) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_wx_code, 7);
        if (o(i16, str) && f(iSa, z16, z17)) {
            return true;
        }
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_personal, 3);
        if (l(i16, str) && f(iSa2, z16, z17)) {
            return true;
        }
        int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_group_chat, 3);
        if (h(i16, str) && f(iSa3, z16, z17)) {
            return true;
        }
        int iSa4 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_pay, 0);
        if (j(i16, str) && f(iSa4, z16, z17)) {
            return true;
        }
        int iSa5 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_wework_chat, 3);
        if (n(i16, str) && f(iSa5, z16, z17)) {
            return true;
        }
        int iSa6 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_wework_group_chat, 3);
        if (i(i16, str, false) && f(iSa6, z16, z17)) {
            return true;
        }
        int iSa7 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_brand_v2, 3);
        if (d(i16, str) && f(iSa7, z16, z17)) {
            return true;
        }
        int iSa8 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_finder, 0);
        if (g(i16, str) && f(iSa8, z16, z17)) {
            return true;
        }
        return f(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_webview_qrcode_allowed_other, 0), z16, z17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.HashSet] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(int r5, java.lang.String r6) {
        /*
            r0 = 19
            r1 = 0
            if (r5 == r0) goto L6
            return r1
        L6:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r5 == 0) goto Ld
            return r1
        Ld:
            boolean r5 = com.tencent.mm.sdk.platformtools.a3.q()
            r0 = 1
            if (r5 != 0) goto L71
            android.os.Looper r5 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            java.lang.String r3 = com.tencent.mm.plugin.scanner.y0.f150651a
            if (r5 != r2) goto L3e
            com.tencent.mm.ipcinvoker.q r5 = com.tencent.mm.ipcinvoker.q.b()
            r5.getClass()
            boolean r2 = com.tencent.mm.ipcinvoker.y.b(r3)
            if (r2 == 0) goto L2e
            goto L3a
        L2e:
            java.util.Map r5 = r5.f64390c
            java.util.concurrent.ConcurrentHashMap r5 = (java.util.concurrent.ConcurrentHashMap) r5
            java.lang.Object r5 = r5.get(r3)
            if (r5 == 0) goto L3a
            r5 = r0
            goto L3b
        L3a:
            r5 = r1
        L3b:
            if (r5 != 0) goto L3e
            goto L71
        L3e:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r2 = 0
            java.lang.Class<com.tencent.mm.plugin.scanner.w0> r4 = com.tencent.mm.plugin.scanner.w0.class
            android.os.Parcelable r2 = com.tencent.mm.ipcinvoker.d0.f(r3, r2, r4)
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r3 = ""
            if (r2 == 0) goto L56
            java.lang.String r4 = "brandCodePrefix"
            java.lang.String r3 = r2.getString(r4, r3)
        L56:
            java.lang.String r2 = "\\|"
            java.lang.String[] r2 = r3.split(r2)
            r3 = r1
        L5d:
            int r4 = r2.length
            if (r3 >= r4) goto L75
            r4 = r2[r3]
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 == 0) goto L69
            goto L6e
        L69:
            r4 = r2[r3]
            r5.add(r4)
        L6e:
            int r3 = r3 + 1
            goto L5d
        L71:
            java.util.Set r5 = a()
        L75:
            java.util.Iterator r5 = r5.iterator()
        L79:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L8c
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r6.startsWith(r2)
            if (r2 == 0) goto L79
            return r0
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.y0.d(int, java.lang.String):boolean");
    }

    public static boolean e(int i16, String str) {
        String strTrim = str.trim();
        return o(i16, strTrim) || d(i16, strTrim) || h(i16, strTrim) || l(i16, strTrim) || n(i16, strTrim) || k(i16, strTrim) || m(i16, strTrim) || g(i16, strTrim);
    }

    public static boolean f(int i16, boolean z16, boolean z17) {
        return z16 ? (i16 & f150666p) != 0 : z17 ? (i16 & f150667q) != 0 : (i16 & f150665o) != 0;
    }

    public static boolean g(int i16, String str) {
        if ((i16 != 19 && i16 != 23) || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150660j) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(int i16, String str) {
        if (i16 != 19 || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150652b) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean i(int i16, String str, boolean z16) {
        if (i16 != 19 || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150655e) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        if (z16) {
            for (String str3 : f150656f) {
                if (str.startsWith(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j(int i16, String str) {
        if (m(i16, str)) {
            return true;
        }
        if (i16 != 19 || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150658h) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(int i16, String str) {
        if (i16 != 19 || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150657g) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(int i16, String str) {
        if (i16 != 19 || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150653c) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(int i16, String str) {
        if (i16 != 22 || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150659i) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(int i16, String str) {
        if (i16 != 19 || x8.K0(str)) {
            return false;
        }
        for (String str2 : f150654d) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.HashSet] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(int r5, java.lang.String r6) {
        /*
            r0 = 22
            r1 = 0
            if (r5 == r0) goto L6
            return r1
        L6:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r5 == 0) goto Ld
            return r1
        Ld:
            boolean r5 = com.tencent.mm.sdk.platformtools.a3.q()
            r0 = 1
            if (r5 != 0) goto L73
            android.os.Looper r5 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            java.lang.String r3 = com.tencent.mm.plugin.scanner.y0.f150651a
            if (r5 != r2) goto L3e
            com.tencent.mm.ipcinvoker.q r5 = com.tencent.mm.ipcinvoker.q.b()
            r5.getClass()
            boolean r2 = com.tencent.mm.ipcinvoker.y.b(r3)
            if (r2 == 0) goto L2e
            goto L3a
        L2e:
            java.util.Map r5 = r5.f64390c
            java.util.concurrent.ConcurrentHashMap r5 = (java.util.concurrent.ConcurrentHashMap) r5
            java.lang.Object r5 = r5.get(r3)
            if (r5 == 0) goto L3a
            r5 = r0
            goto L3b
        L3a:
            r5 = r1
        L3b:
            if (r5 != 0) goto L3e
            goto L73
        L3e:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r2 = 0
            java.lang.Class<com.tencent.mm.plugin.scanner.x0> r4 = com.tencent.mm.plugin.scanner.x0.class
            android.os.Parcelable r2 = com.tencent.mm.ipcinvoker.d0.f(r3, r2, r4)
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r3 = ""
            if (r2 == 0) goto L57
            java.lang.String r4 = "wxCodePrefix"
            java.lang.String r3 = r2.getString(r4, r3)
        L57:
            java.lang.String r2 = "|"
            java.lang.String[] r2 = r3.split(r2)
            r3 = r1
        L5f:
            int r4 = r2.length
            if (r3 >= r4) goto L77
            r4 = r2[r3]
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 == 0) goto L6b
            goto L70
        L6b:
            r4 = r2[r3]
            r5.add(r4)
        L70:
            int r3 = r3 + 1
            goto L5f
        L73:
            java.util.Set r5 = b()
        L77:
            java.util.Iterator r5 = r5.iterator()
        L7b:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L8e
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r6.startsWith(r2)
            if (r2 == 0) goto L7b
            return r0
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.y0.o(int, java.lang.String):boolean");
    }
}
