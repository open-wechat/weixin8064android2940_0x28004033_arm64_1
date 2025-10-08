package rj1;

import android.net.Uri;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.vfs.r6;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class c1 implements sj1.f0 {
    public void a(String str, String str2, String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (str2 == null) {
            return;
        }
        m2.j("MicroMsg.WebPrefetcherCacheManager", "clearPrefetchContent webId: " + str + ", bizId: " + str2, null);
        r6 r6VarO = lh4.y.N.O(str2);
        if (r6VarO.m()) {
            r6VarO.l();
        }
        r4 r4Var = (r4) p2.f89037c.d(str2);
        if (r4Var != null) {
            r4Var.remove(str2);
        }
        if (str == null) {
            str = "";
        }
        r4 r4Var2 = (r4) fl1.p.f231302b.d(str);
        if (r4Var2 != null) {
            r4Var2.R(str);
        }
    }

    public sj1.c0 b(String url, String str) {
        sj1.c0 c0Var;
        kotlin.jvm.internal.o.g(url, "url");
        fl1.q qVar = fl1.q.f231303a;
        String strI = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.i(url, false);
        lh4.b bVar = lh4.y.N;
        y3 y3Var = p2.f89037c;
        Boolean bool = Boolean.TRUE;
        boolean z16 = false;
        sj1.c0 c0VarR = new fl1.o(url, strI, bVar, y3Var, null, null, bool, null, false, null, null, 1968, null).r();
        if (c0VarR != null) {
            return c0VarR;
        }
        String strB = str == null || str.length() == 0 ? qVar.b(url, null, true) : str;
        if (strB.length() == 0) {
            c0Var = null;
        } else {
            m2.j("MicroMsg.WebPrefetcherCacheManager", "getPrefetchContentResp id: %s, prefetchInfoId: %s", strI, strB);
            fl1.p pVar = fl1.p.f231301a;
            String strS = fl1.p.f231302b.s(strB, "");
            String str2 = strS == null ? "" : strS;
            if (str2.length() > 0) {
                z16 = true;
            }
            if (!z16) {
                return c0VarR;
            }
            c0Var = null;
            sj1.c0 c0VarR2 = new fl1.o(url, str2, bVar, y3Var, null, null, bool, null, false, null, null, 1968, null).r();
            if (c0VarR2 != null) {
                c0VarR2.f356773m = true;
                c0VarR2.f356761a = url;
                return c0VarR2;
            }
        }
        return c0Var;
    }

    public int c(String str) {
        y3 y3Var = ml1.a.f305772a;
        if (str == null) {
            return 0;
        }
        String strI = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.i(str, false);
        r4 r4Var = (r4) ml1.a.f305772a.d(strI);
        if (r4Var != null) {
            return r4Var.getInt(strI, 0);
        }
        return 0;
    }

    public boolean d(int i16, String str) {
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("appbrand");
        boolean z16 = true;
        boolean zB = (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_webview_async_entrance2, 58) & i16) > 0;
        if (!zB && i16 == 4) {
            if (!(str == null || wk5.n0.K(str))) {
                try {
                    zB = kotlin.jvm.internal.o.b(Uri.parse(str).getHost(), "wzq.tenpay.com");
                } catch (Exception e16) {
                    m2.e("MicroMsg.WebPrefetchServiceImpl", "isEntranceOpen ex=" + e16.getMessage(), null);
                }
            }
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16 || !vk4.i.i(str) || i16 == 2) {
            return zB;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0093 A[PHI: r1
  0x0093: PHI (r1v8 int) = (r1v7 int), (r1v12 int) binds: [B:77:0x0076, B:79:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.lang.String r15, int r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21) {
        /*
            Method dump skipped, instructions count: 187
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj1.c1.e(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(java.util.List r7, int r8) {
        /*
            r6 = this;
            java.lang.String r0 = "auths"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.Class<lz.h> r0 = lz.h.class
            bv4.m r0 = bv4.n0.c(r0)
            lz.h r0 = (lz.h) r0
            java.lang.String r1 = "appbrand"
            kz.a r0 = (kz.a) r0
            r0.da(r1)
            r0 = 0
            boolean r8 = r6.d(r8, r0)
            if (r8 != 0) goto L1c
            return
        L1c:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L25:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r7.next()
            r1 = r0
            sj1.b0 r1 = (sj1.b0) r1
            java.lang.String r2 = r1.f356750a
            java.lang.String r3 = "url"
            kotlin.jvm.internal.o.f(r2, r3)
            boolean r2 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2.g(r2)
            if (r2 == 0) goto L5b
            java.lang.String r2 = r1.f356750a
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r4 = ":"
            r5 = 0
            boolean r2 = wk5.n0.y(r2, r4, r5)
            if (r2 == 0) goto L5c
            java.lang.String r1 = r1.f356750a
            kotlin.jvm.internal.o.f(r1, r3)
            java.lang.String r2 = "http"
            boolean r1 = wk5.i0.w(r1, r2, r5)
            if (r1 != 0) goto L5c
        L5b:
            r5 = 1
        L5c:
            if (r5 != 0) goto L25
            r8.add(r0)
            goto L25
        L62:
            r0 = -1
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2.j(r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rj1.c1.f(java.util.List, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0013 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(long r17, java.util.List r19) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj1.c1.g(long, java.util.List):void");
    }

    public void h(List preAuthInfoList) {
        kotlin.jvm.internal.o.g(preAuthInfoList, "preAuthInfoList");
        g(-1L, preAuthInfoList);
    }

    public void i(List preAuthInfoList) {
        kotlin.jvm.internal.o.g(preAuthInfoList, "preAuthInfoList");
        m2.j("MicroMsg.WebPrefetchServiceImpl", "preloadVideo:" + Integer.valueOf(preAuthInfoList.size()), null);
        if (preAuthInfoList.isEmpty()) {
            m2.e("MicroMsg.WebPrefetchServiceImpl", "preloadVideo preAuthInfoList is null or empty", null);
            return;
        }
        Iterator it = preAuthInfoList.iterator();
        while (it.hasNext()) {
            sj1.b0 b0Var = (sj1.b0) it.next();
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.q.f89041a.e(b0Var.f356750a, -1, b0Var.f356758i);
        }
    }
}
