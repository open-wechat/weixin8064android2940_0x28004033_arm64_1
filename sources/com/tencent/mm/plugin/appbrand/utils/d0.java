package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes6.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentMap f85165a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f85166b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final String f85167c;

    static {
        String strD = vj0.b.D();
        if (!strD.endsWith("/")) {
            strD = strD.concat("/");
        }
        String str = strD + "wxacache/";
        f85167c = str;
        w6.v(str);
    }

    public static String a(String str) {
        return String.format("%s%s", f85167c, !x8.K0(str) ? rj.k.g(str.getBytes()) : null);
    }

    public static boolean b(String str, String str2) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandLiveFileLoadHelper.javayhu", "isMd5Valid target nil, no check", null);
            return true;
        }
        String strE = rj.k.e(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandLiveFileLoadHelper.javayhu", "isMd5Valid file:%s target:%s", strE, str);
        return str.equals(strE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.tencent.mm.plugin.appbrand.jsapi.l r8, java.lang.String r9, java.lang.String r10, com.tencent.mm.plugin.appbrand.utils.c0 r11) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.d0.c(com.tencent.mm.plugin.appbrand.jsapi.l, java.lang.String, java.lang.String, com.tencent.mm.plugin.appbrand.utils.c0):void");
    }
}
