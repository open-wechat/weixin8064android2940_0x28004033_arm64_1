package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class j0 {

    /* renamed from: a */
    public static final j0 f81114a = new j0();

    public final boolean a() {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_open_cronet_ws, 0) == 1) {
            int i16 = uk.b.f373543a;
            m2.j("WsSwitcherLogic", "expt enable. use cronet ws", null);
            jd1.b.a(a3.f181960a);
            return true;
        }
        if (b()) {
            int i17 = uk.b.f373543a;
            m2.j("WsSwitcherLogic", "tryLoadWcWssOnce success, use wc wss", null);
            return false;
        }
        int i18 = uk.b.f373543a;
        m2.j("WsSwitcherLogic", "tryLoadWcWssOnce failed, use cronet ws", null);
        jd1.b.a(a3.f181960a);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            r10 = this;
            java.lang.Class<com.tencent.mm.udr.e0> r0 = com.tencent.mm.udr.e0.class
            bv4.m r1 = bv4.n0.c(r0)
            kotlin.jvm.internal.o.d(r1)
            com.tencent.mm.udr.e0 r1 = (com.tencent.mm.udr.e0) r1
            com.tencent.mm.udr.r0 r1 = (com.tencent.mm.udr.r0) r1
            java.lang.String r2 = "ilinkres_55e88e46"
            java.lang.String r3 = "libwcwss"
            com.tencent.mm.udr.api.WxUdrResource r4 = r1.ma(r2, r3)
            java.lang.String r5 = "libmmwcwss"
            com.tencent.mm.udr.api.WxUdrResource r1 = r1.ma(r2, r5)
            java.lang.String r6 = ""
            if (r4 == 0) goto L24
            java.lang.String r7 = r4.getPath()
            goto L25
        L24:
            r7 = r6
        L25:
            if (r1 == 0) goto L2b
            java.lang.String r6 = r1.getPath()
        L2b:
            r8 = 1
            r9 = 0
            if (r4 == 0) goto L52
            if (r1 == 0) goto L52
            int r4 = r4.version
            if (r4 < r8) goto L52
            int r1 = r1.version
            r4 = 2
            if (r1 < r4) goto L52
            int r1 = r7.length()
            if (r1 <= 0) goto L42
            r1 = r8
            goto L43
        L42:
            r1 = r9
        L43:
            if (r1 == 0) goto L52
            int r1 = r6.length()
            if (r1 <= 0) goto L4d
            r1 = r8
            goto L4e
        L4d:
            r1 = r9
        L4e:
            if (r1 == 0) goto L52
            r1 = r8
            goto L53
        L52:
            r1 = r9
        L53:
            r4 = 0
            if (r1 != 0) goto L77
            bv4.m r0 = bv4.n0.c(r0)
            kotlin.jvm.internal.o.d(r0)
            com.tencent.mm.udr.e0 r0 = (com.tencent.mm.udr.e0) r0
            com.tencent.mm.udr.api.CheckParameterModel r1 = new com.tencent.mm.udr.api.CheckParameterModel
            java.lang.String[] r3 = new java.lang.String[]{r5, r3}
            java.util.ArrayList r3 = ph5.c0.d(r3)
            r1.<init>(r2, r3, r9, r4)
            com.tencent.mm.plugin.appbrand.networking.i0 r2 = new com.tencent.mm.plugin.appbrand.networking.i0
            r2.<init>()
            com.tencent.mm.udr.r0 r0 = (com.tencent.mm.udr.r0) r0
            r0.da(r1, r2)
            return r9
        L77:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "tryLoadWcWssOnce wsPath: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = ", mmWsPath: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            int r1 = uk.b.f373543a
            java.lang.String r1 = "WsSwitcherLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            java.lang.String r0 = "owl"
            eo.d0.n(r0)     // Catch: java.lang.UnsatisfiedLinkError -> Laf
            eo.b0 r0 = eo.b0.f222274a     // Catch: java.lang.UnsatisfiedLinkError -> Laf
            java.lang.System.load(r7)     // Catch: java.lang.UnsatisfiedLinkError -> Laf
            java.lang.String r0 = "ssl"
            eo.d0.n(r0)     // Catch: java.lang.UnsatisfiedLinkError -> Laf
            java.lang.String r0 = "crypto"
            eo.d0.n(r0)     // Catch: java.lang.UnsatisfiedLinkError -> Laf
            java.lang.System.load(r6)     // Catch: java.lang.UnsatisfiedLinkError -> Laf
            return r8
        Laf:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to load WSS libraries: "
            r2.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.networking.j0.b():boolean");
    }
}
