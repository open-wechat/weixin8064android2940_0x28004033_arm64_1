package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class f0 implements p1 {

    /* renamed from: h */
    public static final z f71774h = new z(null);

    /* renamed from: i */
    public static final Map f71775i = new LinkedHashMap();

    /* renamed from: d */
    public v1 f71776d;

    /* renamed from: e */
    public final r4 f71777e;

    /* renamed from: f */
    public final di5.l f71778f;

    /* renamed from: g */
    public final di5.p f71779g;

    public f0(long j16, String storageFileNamePrefix) {
        r4 r4VarH;
        kotlin.jvm.internal.o.g(storageFileNamePrefix, "storageFileNamePrefix");
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandMMKVStorage", "getMMKV uin:" + j16, null);
        if (storageFileNamePrefix.length() > 0) {
            r4VarH = r4.H(storageFileNamePrefix + j16);
            kotlin.jvm.internal.o.d(r4VarH);
        } else {
            r4VarH = r4.H("AppBrandMMKVStorage" + j16);
            kotlin.jvm.internal.o.d(r4VarH);
        }
        this.f71777e = r4VarH;
        this.f71778f = new c0(this);
        this.f71779g = new e0(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public int A(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        int iD = 0;
        for (int i16 : z1.f(appId, this.f71778f, this.f71779g)) {
            iD += d(i16, appId);
        }
        return iD;
    }

    public void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        kotlin.jvm.internal.o.d(str);
        di5.l getter = this.f71778f;
        di5.p setter = this.f71779g;
        for (int i16 : z1.f(str, getter, setter)) {
            i(i16, str, 0);
        }
        e(str, new b0(this));
        kotlin.jvm.internal.o.g(getter, "getter");
        kotlin.jvm.internal.o.g(setter, "setter");
        ((e0) setter).invoke(z1.d(str, "@@@TOTAL@STORAGE@ID@@@"), "");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public void b(int i16, String str) {
        if (x8.K0(str)) {
            return;
        }
        String str2 = i16 == 0 ? str + "__" : i16 + "__" + str + "__";
        r4 r4Var = this.f71777e;
        String[] strArrB = r4Var.b();
        if (strArrB == null) {
            strArrB = new String[0];
        }
        for (String str3 : strArrB) {
            kotlin.jvm.internal.o.d(str3);
            if (wk5.i0.w(str3, str2, false)) {
                r4Var.remove(str3);
            }
        }
        kotlin.jvm.internal.o.d(str);
        i(i16, str, 0);
        z1.h(str, i16, this.f71778f, this.f71779g);
    }

    public final int c(String str) {
        String string = this.f71777e.getString(str, "");
        try {
            return Integer.parseInt(j(string != null ? string : "").f71736c);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public final int d(int i16, String str) {
        return x8.O(this.f71777e.getString(z1.e(i16, str, "@@@TOTAL@DATA@SIZE@@@", "++"), ""), 0);
    }

    public final void e(String appId, di5.l block) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(block, "block");
        String pattern = "^([1-9]\\d*__)?" + appId + "__.+$";
        kotlin.jvm.internal.o.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String[] strArrB = this.f71777e.b();
        if (strArrB == null) {
            strArrB = new String[0];
        }
        for (String str : strArrB) {
            kotlin.jvm.internal.o.d(str);
            if (patternCompile.matcher(str).matches()) {
                block.invoke(str);
            }
        }
    }

    public int f(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        e(appId, new d0(f0Var));
        return f0Var.f292775d;
    }

    public n1 g(int i16, String str, String str2, String str3, String dataType, int i17) {
        kotlin.jvm.internal.o.g(dataType, "dataType");
        if (x8.K0(str) || x8.K0(str2)) {
            return n1.MISSING_PARAMS;
        }
        kotlin.jvm.internal.o.d(str);
        return h(i16, str, str2, str3, i17, dataType, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.appbrand.appstorage.n1 h(int r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, int r28, java.lang.String r29, boolean r30) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.f0.h(int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, boolean):com.tencent.mm.plugin.appbrand.appstorage.n1");
    }

    public final void i(int i16, String str, int i17) {
        this.f71777e.putString(z1.e(i16, str, "@@@TOTAL@DATA@SIZE@@@", "++"), String.valueOf(i17));
    }

    public final a0 j(String str) {
        String[] strArr = (String[]) new wk5.t("#").e(str, 3).toArray(new String[0]);
        return strArr.length == 3 ? new a0(strArr[2], strArr[0], strArr[1]) : new a0("", "", "");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 l(int i16, String str, String str2, String str3, String dataType) {
        kotlin.jvm.internal.o.g(dataType, "dataType");
        return g(i16, str, str2, str3, dataType, z1.b(str2, str3));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x005c  */
    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object[] n(int r23, java.lang.String r24, java.lang.String r25) throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.f0.n(int, java.lang.String, java.lang.String):java.lang.Object[]");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public n1 o(int i16, String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return n1.MISSING_PARAMS;
        }
        kotlin.jvm.internal.o.d(str);
        kotlin.jvm.internal.o.d(str2);
        String strE = z1.e(i16, str, str2, "__");
        int iMax = Math.max(0, d(i16, str) + (-c(strE)));
        i(i16, str, iMax);
        this.f71777e.remove(strE);
        if (iMax <= 0) {
            z1.h(str, i16, this.f71778f, this.f71779g);
        }
        return n1.NONE;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public Object[] p(int i16, String str) {
        if (str == null) {
            return new Object[]{ph5.p0.f327427d, 0, 0};
        }
        ArrayList arrayList = new ArrayList();
        String strConcat = i16 == 0 ? str.concat("__") : i16 + "__" + str + "__";
        String[] strArrB = this.f71777e.b();
        if (strArrB == null) {
            strArrB = new String[0];
        }
        for (String str2 : strArrB) {
            kotlin.jvm.internal.o.d(str2);
            if (wk5.i0.w(str2, strConcat, false)) {
                arrayList.add(wk5.i0.r(str2, strConcat, "", false));
            }
        }
        return new Object[]{arrayList, Integer.valueOf(d(i16, str)), Integer.valueOf(z1.g(i16, str))};
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0033  */
    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.appstorage.n1 r(int r10, java.lang.String r11, java.util.List r12) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            r9 = this;
            java.lang.String r0 = "kvInfo"
            kotlin.jvm.internal.o.g(r12, r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r0 != 0) goto L9f
            boolean r0 = r12.isEmpty()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            goto L2e
        L14:
            java.util.Iterator r0 = r12.iterator()
        L18:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r0.next()
            com.tencent.mm.plugin.appbrand.appstorage.o1 r3 = (com.tencent.mm.plugin.appbrand.appstorage.o1) r3
            java.lang.String r3 = r3.f71890a
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 == 0) goto L18
            r0 = r1
            goto L2f
        L2e:
            r0 = r2
        L2f:
            if (r0 == 0) goto L33
            goto L9f
        L33:
            kotlin.jvm.internal.o.d(r11)
            java.util.Iterator r0 = r12.iterator()
            r3 = r2
            r4 = r3
        L3c:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L62
            java.lang.Object r5 = r0.next()
            com.tencent.mm.plugin.appbrand.appstorage.o1 r5 = (com.tencent.mm.plugin.appbrand.appstorage.o1) r5
            java.lang.String r6 = r5.f71890a
            java.lang.String r7 = r5.f71891b
            int r6 = com.tencent.mm.plugin.appbrand.appstorage.z1.b(r6, r7)
            int r3 = r3 + r6
            java.lang.String r5 = r5.f71890a
            kotlin.jvm.internal.o.d(r5)
            java.lang.String r6 = "__"
            java.lang.String r5 = com.tencent.mm.plugin.appbrand.appstorage.z1.e(r10, r11, r5, r6)
            int r5 = r9.c(r5)
            int r4 = r4 + r5
            goto L3c
        L62:
            int r3 = r3 - r4
            int r0 = r9.d(r10, r11)
            int r0 = r0 + r3
            int r3 = com.tencent.mm.plugin.appbrand.appstorage.z1.g(r10, r11)
            if (r0 < r3) goto L6f
            goto L70
        L6f:
            r1 = r2
        L70:
            if (r1 == 0) goto L75
            com.tencent.mm.plugin.appbrand.appstorage.n1 r10 = com.tencent.mm.plugin.appbrand.appstorage.n1.QUOTA_REACHED
            return r10
        L75:
            java.util.Iterator r12 = r12.iterator()
        L79:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r12.next()
            com.tencent.mm.plugin.appbrand.appstorage.o1 r0 = (com.tencent.mm.plugin.appbrand.appstorage.o1) r0
            java.lang.String r4 = r0.f71890a
            java.lang.String r5 = r0.f71891b
            int r6 = com.tencent.mm.plugin.appbrand.appstorage.z1.b(r4, r5)
            java.lang.String r7 = r0.f71892c
            java.lang.String r0 = "dataType"
            kotlin.jvm.internal.o.f(r7, r0)
            r8 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r1.h(r2, r3, r4, r5, r6, r7, r8)
            goto L79
        L9c:
            com.tencent.mm.plugin.appbrand.appstorage.n1 r10 = com.tencent.mm.plugin.appbrand.appstorage.n1.NONE
            return r10
        L9f:
            com.tencent.mm.plugin.appbrand.appstorage.n1 r10 = com.tencent.mm.plugin.appbrand.appstorage.n1.MISSING_PARAMS
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.f0.r(int, java.lang.String, java.util.List):com.tencent.mm.plugin.appbrand.appstorage.n1");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.p1
    public List x(int i16, String str, List keys) {
        kotlin.jvm.internal.o.g(keys, "keys");
        ArrayList arrayList = new ArrayList();
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            arrayList.add(n(i16, str, (String) it.next()));
        }
        return arrayList;
    }
}
