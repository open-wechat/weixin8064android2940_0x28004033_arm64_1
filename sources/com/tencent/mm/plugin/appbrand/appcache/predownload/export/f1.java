package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.da;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.i5;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes8.dex */
public final class f1 extends bv4.w implements i5 {

    /* renamed from: d */
    public final ConcurrentHashMap f71393d = new ConcurrentHashMap();

    static {
        new b1(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0049  */
    @Override // com.tencent.mm.plugin.appbrand.service.i5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean C4(java.lang.String r5, int r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto Lc
            int r1 = r5.length()
            if (r1 != 0) goto La
            goto Lc
        La:
            r1 = r0
            goto Ld
        Lc:
            r1 = 1
        Ld:
            if (r1 == 0) goto L10
            return r0
        L10:
            java.lang.Class<com.tencent.mm.plugin.appbrand.app.h9> r1 = com.tencent.mm.plugin.appbrand.app.h9.class
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.plugin.appbrand.app.h9 r1 = (com.tencent.mm.plugin.appbrand.app.h9) r1
            r1.getClass()
            com.tencent.mm.plugin.appbrand.app.h9.Ra()
            r1 = 0
            if (r6 != 0) goto L49
            h21.s3 r2 = com.tencent.mm.plugin.appbrand.app.h9.Pa()
            java.lang.String r3 = "versionInfo"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            h21.b5 r2 = r2.v1(r5, r3)
            if (r2 == 0) goto L37
            com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo r2 = r2.F0()
            goto L38
        L37:
            r2 = r1
        L38:
            if (r2 == 0) goto L49
            int r3 = r2.f73023d
            if (r3 <= 0) goto L49
            com.tencent.mm.plugin.appbrand.appcache.z9 r3 = com.tencent.mm.plugin.appbrand.app.h9.ga()
            int r2 = r2.f73023d
            java.util.List r5 = r3.x(r5, r6, r2)
            goto L52
        L49:
            com.tencent.mm.plugin.appbrand.appcache.z9 r2 = com.tencent.mm.plugin.appbrand.app.h9.ga()
            r3 = -1
            java.util.List r5 = r2.x(r5, r6, r3)
        L52:
            java.lang.String r6 = "run(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            java.util.Iterator r5 = r5.iterator()
            boolean r6 = r5.hasNext()
            if (r6 != 0) goto L62
            goto L85
        L62:
            java.lang.Object r1 = r5.next()
            boolean r6 = r5.hasNext()
            if (r6 != 0) goto L6d
            goto L85
        L6d:
            r6 = r1
            com.tencent.mm.plugin.appbrand.appcache.w8 r6 = (com.tencent.mm.plugin.appbrand.appcache.w8) r6
            int r6 = r6.field_version
        L72:
            java.lang.Object r2 = r5.next()
            r3 = r2
            com.tencent.mm.plugin.appbrand.appcache.w8 r3 = (com.tencent.mm.plugin.appbrand.appcache.w8) r3
            int r3 = r3.field_version
            if (r6 >= r3) goto L7f
            r1 = r2
            r6 = r3
        L7f:
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L72
        L85:
            com.tencent.mm.plugin.appbrand.appcache.w8 r1 = (com.tencent.mm.plugin.appbrand.appcache.w8) r1
            if (r1 == 0) goto L90
            com.tencent.mm.plugin.appbrand.appcache.t7 r5 = com.tencent.mm.plugin.appbrand.appcache.t7.f71567a
            boolean r5 = r5.a(r1)
            return r5
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1.C4(java.lang.String, int):boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.service.i5
    public w8 L5(String str, int i16, int i17) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ((h9) bv4.n0.c(h9.class)).getClass();
        h9.Ra();
        w8 w8VarW = i17 == 0 ? h9.ga().W(str, i16, new String[0]) : h9.ga().C(str, i17, i16, new String[0]);
        if (w8VarW != null) {
            String str2 = w8VarW.field_pkgPath;
            if (!(str2 == null || str2.length() == 0) && w6.k(w8VarW.field_pkgPath)) {
                r6 r6Var = new r6(w8VarW.field_pkgPath);
                String[] strArr = {w8VarW.field_versionMd5, w8VarW.field_NewMd5};
                long j16 = w8VarW.field_checksum;
                if ((j16 <= 0 || !da.Ca(r6Var, j16, str, "getPkgRecord", null)) ? da.Fa(r6Var, strArr, str, "getPkgRecord", null) : true) {
                    return w8VarW;
                }
            }
        }
        return null;
    }

    public final List aa() {
        return new LinkedList(this.f71393d.values());
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x007a  */
    @Override // com.tencent.mm.plugin.appbrand.service.i5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.appcache.w8 ag(java.lang.String r8, int r9) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = this;
            r0 = 1
            r1 = 0
            if (r8 == 0) goto Ld
            int r2 = r8.length()
            if (r2 != 0) goto Lb
            goto Ld
        Lb:
            r2 = r1
            goto Le
        Ld:
            r2 = r0
        Le:
            r3 = 0
            if (r2 == 0) goto L12
            return r3
        L12:
            java.lang.Class<com.tencent.mm.plugin.appbrand.app.h9> r2 = com.tencent.mm.plugin.appbrand.app.h9.class
            bv4.m r2 = bv4.n0.c(r2)
            com.tencent.mm.plugin.appbrand.app.h9 r2 = (com.tencent.mm.plugin.appbrand.app.h9) r2
            r2.getClass()
            com.tencent.mm.plugin.appbrand.app.h9.Ra()
            com.tencent.mm.plugin.appbrand.appcache.z9 r2 = com.tencent.mm.plugin.appbrand.app.h9.ga()
            java.util.List r9 = r2.u(r8, r9)
            java.lang.String r2 = "selectAllIncludingModule\u2026By_appId_versionType(...)"
            kotlin.jvm.internal.o.f(r9, r2)
            com.tencent.mm.plugin.appbrand.appcache.predownload.export.d1 r2 = new com.tencent.mm.plugin.appbrand.appcache.predownload.export.d1
            r2.<init>()
            com.tencent.mm.plugin.appbrand.appcache.predownload.export.e1 r4 = new com.tencent.mm.plugin.appbrand.appcache.predownload.export.e1
            r4.<init>(r2)
            java.util.List r9 = ph5.n0.D0(r9, r4)
            java.util.Iterator r9 = r9.iterator()
        L3f:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto La2
            java.lang.Object r2 = r9.next()
            com.tencent.mm.plugin.appbrand.appcache.w8 r2 = (com.tencent.mm.plugin.appbrand.appcache.w8) r2
            java.lang.String r4 = r2.field_pkgPath
            boolean r4 = com.tencent.mm.vfs.w6.k(r4)
            if (r4 != 0) goto L54
            goto L3f
        L54:
            java.lang.String r4 = r2.field_appId
            boolean r4 = kotlin.jvm.internal.o.b(r8, r4)
            if (r4 == 0) goto L5d
            return r2
        L5d:
            java.lang.String r4 = r2.field_appId
            if (r4 == 0) goto L7a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r8)
            java.lang.String r6 = "$__APP__"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            boolean r4 = wk5.i0.w(r4, r5, r1)
            if (r4 != r0) goto L7a
            r4 = r0
            goto L7b
        L7a:
            r4 = r1
        L7b:
            if (r4 == 0) goto L7e
            return r2
        L7e:
            com.tencent.mm.plugin.appbrand.appcache.h8 r4 = new com.tencent.mm.plugin.appbrand.appcache.h8
            java.lang.String r5 = r2.field_pkgPath
            r4.<init>(r5)
            boolean r5 = r4.a()     // Catch: java.lang.Throwable -> L9b
            if (r5 == 0) goto L97
            java.lang.String r5 = "/app-config.json"
            com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info r5 = r4.openReadPartialInfo(r5)     // Catch: java.lang.Throwable -> L9b
            if (r5 == 0) goto L97
            ai5.b.a(r4, r3)
            return r2
        L97:
            ai5.b.a(r4, r3)
            goto L3f
        L9b:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L9d
        L9d:
            r9 = move-exception
            ai5.b.a(r4, r8)
            throw r9
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.predownload.export.f1.ag(java.lang.String, int):com.tencent.mm.plugin.appbrand.appcache.w8");
    }

    @Override // com.tencent.mm.plugin.appbrand.service.i5
    public void ve(String str, int i16) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.f71393d.put(str, new c1(str, 0, i16));
    }
}
