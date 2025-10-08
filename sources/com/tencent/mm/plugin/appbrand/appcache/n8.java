package com.tencent.mm.plugin.appbrand.appcache;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public class n8 extends k11.b {
    public n8(String str, int i16, int i17, String str2) {
        super(String.format("WxaPkg_%s_%d", str, Integer.valueOf(i17)), f(str, i17), str2, str, i17, i16);
    }

    public static String f(String str, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        return m8.e(str) + String.format("_%d_%d.wxapkg", Integer.valueOf(str.hashCode()), Integer.valueOf(i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String g(java.lang.String r11, java.lang.String r12) {
        /*
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r0 = ""
            if (r12 != 0) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r12
        L9:
            java.lang.String r2 = com.tencent.mm.plugin.appbrand.appcache.m8.d()
            boolean r1 = r1.startsWith(r2)
            r2 = 0
            if (r1 != 0) goto L15
            return r2
        L15:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            if (r1 == 0) goto L1d
        L1b:
            r12 = r2
            goto L6f
        L1d:
            com.tencent.mm.vfs.z7 r1 = com.tencent.mm.vfs.z7.a(r12)
            r3 = 0
            java.lang.String r4 = r1.f199965f
            if (r4 == 0) goto L3f
            java.lang.String r8 = com.tencent.mm.vfs.e8.k(r4, r3, r3)
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto L3f
            com.tencent.mm.vfs.z7 r4 = new com.tencent.mm.vfs.z7
            java.lang.String r6 = r1.f199963d
            java.lang.String r7 = r1.f199964e
            java.lang.String r9 = r1.f199966g
            java.lang.String r10 = r1.f199967h
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10)
            r1 = r4
        L3f:
            com.tencent.mm.vfs.b3 r4 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r1 = r4.o(r1, r2)
            boolean r4 = r1.a()
            if (r4 != 0) goto L4c
            goto L5b
        L4c:
            com.tencent.mm.vfs.q2 r4 = r1.f199952a
            java.lang.String r1 = r1.f199953b
            com.tencent.mm.vfs.x1 r1 = r4.m(r1)
            if (r1 == 0) goto L5b
            boolean r1 = r1.f199922f
            if (r1 == 0) goto L5b
            r3 = 1
        L5b:
            if (r3 == 0) goto L5e
            goto L1b
        L5e:
            java.lang.String r12 = wm5.c.d(r12)
            if (r12 != 0) goto L65
            goto L66
        L65:
            r0 = r12
        L66:
            java.lang.String r1 = ".wxapkg"
            boolean r0 = r0.endsWith(r1)
            if (r0 != 0) goto L6f
            goto L1b
        L6f:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            if (r0 == 0) goto L76
            return r2
        L76:
            com.tencent.mm.vfs.r6 r0 = new com.tencent.mm.vfs.r6
            java.lang.String r11 = com.tencent.mm.plugin.appbrand.appcache.m8.e(r11)
            r0.<init>(r11, r12)
            java.lang.String r11 = r0.o()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.n8.g(java.lang.String, java.lang.String):java.lang.String");
    }
}
