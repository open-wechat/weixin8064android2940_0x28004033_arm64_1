package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public static final f2 f79071a = new f2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f79072b = oh5.h.a(e2.f79070d);

    /* renamed from: c, reason: collision with root package name */
    public static final String f79073c = "--enable-wasm-in-lite-mode --lite-mode";

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f79074d = {":appbrand0", ":appbrand2", ":appbrand3"};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f79075e = {":appbrand1", ":appbrand4"};

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r4 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            java.lang.String r1 = "WeAppV8LiteStrategy#enableV8Lite"
            if (r0 == 0) goto L20
            oh5.g r0 = com.tencent.mm.plugin.appbrand.jsruntime.f2.f79072b
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.tencent.mm.sdk.platformtools.r4 r2 = com.tencent.mm.sdk.platformtools.r4.G()
            if (r2 == 0) goto L38
            r2.C(r1, r0)
            goto L38
        L20:
            boolean r0 = r4.c()
            r2 = 0
            if (r0 == 0) goto L37
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.G()
            if (r0 == 0) goto L32
            boolean r0 = r0.getBoolean(r1, r2)
            goto L33
        L32:
            r0 = r2
        L33:
            if (r0 == 0) goto L37
            r0 = 1
            goto L38
        L37:
            r0 = r2
        L38:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "enable#get, "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.AppBrand.WeAppV8LiteStrategy"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsruntime.f2.a():boolean");
    }

    public final boolean b() {
        boolean z16 = c() && a();
        m2.j("MicroMsg.AppBrand.WeAppV8LiteStrategy", "enableForMe#get, " + z16, null);
        return z16;
    }

    public final boolean c() {
        String str;
        String[] strArr = f79074d;
        int length = strArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                str = null;
                break;
            }
            str = strArr[i16];
            String str2 = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(str2, "getProcessName(...)");
            kotlin.jvm.internal.o.d(str);
            if (wk5.i0.l(str2, str, false)) {
                break;
            }
            i16++;
        }
        return str != null;
    }
}
