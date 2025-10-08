package qw;

import bv4.w;
import com.tencent.mm.pluginsdk.res.downloader.checkresupdate.c0;
import com.tencent.mm.pluginsdk.res.downloader.model.j0;
import com.tencent.mm.pluginsdk.res.downloader.model.l0;
import com.tencent.mm.pluginsdk.res.downloader.model.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.Locale;

@cv4.b
/* loaded from: classes10.dex */
public class a extends w implements rw.r {
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(int r7) {
        /*
            r6 = this;
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p r0 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c()
            r0.getClass()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "doCheck, resType = %d"
            java.lang.String r2 = "MicroMsg.ResDownloader.CheckResUpdateHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            java.lang.Class<c70.n2> r0 = c70.n2.class
            bv4.m r0 = bv4.n0.c(r0)
            c70.n2 r0 = (c70.n2) r0
            com.tencent.mm.feature.performance.q r0 = (com.tencent.mm.feature.performance.q) r0
            r0.getClass()
            r0 = 84
            boolean r1 = nh.d.h(r0)
            r3 = 0
            if (r1 == 0) goto L85
            wg.t r1 = wg.t.k()
            wg.c r1 = r1.c()
            java.lang.Class<c70.r2> r4 = c70.r2.class
            bv4.m r5 = bv4.n0.c(r4)
            c70.r2 r5 = (c70.r2) r5
            com.tencent.mm.feature.performance.q r5 = (com.tencent.mm.feature.performance.q) r5
            r5.Ca(r7, r1)
            java.lang.Class<c70.q2> r5 = c70.q2.class
            bv4.m r5 = bv4.n0.c(r5)
            c70.q2 r5 = (c70.q2) r5
            com.tencent.mm.feature.performance.q r5 = (com.tencent.mm.feature.performance.q) r5
            r5.getClass()
            boolean r5 = nh.i0.f311270b
            if (r5 == 0) goto L59
            java.lang.String r1 = "skip doCheck for low energy: doze mode on!"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r3)
            goto L71
        L59:
            boolean r5 = wg.t.o()
            if (r5 == 0) goto L73
            boolean r5 = r1.e()
            if (r5 != 0) goto L73
            boolean r1 = r1.d()
            if (r1 != 0) goto L73
            java.lang.String r1 = "skip doCheck for low energy: bg & non-charging!"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r3)
        L71:
            r1 = 1
            goto L74
        L73:
            r1 = 0
        L74:
            if (r1 == 0) goto L85
            bv4.m r1 = bv4.n0.c(r4)
            c70.r2 r1 = (c70.r2) r1
            com.tencent.mm.feature.performance.q r1 = (com.tencent.mm.feature.performance.q) r1
            r1.getClass()
            long r0 = (long) r0
            yh.o.a(r0)
        L85:
            rg0.m r0 = rg0.j1.b()
            boolean r0 = r0.n()
            nt0.l8 r1 = nt0.l8.f314322c
            java.lang.String r4 = "login_user_name"
            java.lang.String r5 = ""
            java.lang.String r1 = r1.a(r4, r5)
            boolean r1 = r1.equals(r5)
            if (r0 != 0) goto La5
            if (r1 == 0) goto La5
            java.lang.String r7 = "doCheck, not login, skip"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r3)
            goto Lb3
        La5:
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.k0 r0 = new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.k0
            r0.<init>(r7)
            rg0.y r7 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r7 = r7.f345592b
            r7.g(r0)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qw.a.aa(int):void");
    }

    public List da(int i16) {
        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c().getClass();
        l0 l0Var = j0.f179380a;
        String str = String.format(Locale.ENGLISH, "%s.%%.data", Integer.valueOf(i16));
        if (!l0Var.f179387e) {
            return null;
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return l0Var.f179383a.O0(str);
        } finally {
            m2.j("MicroMsg.ResDownloaderCore", "queryForKeyLike %s, cost:%d", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public String fa(int i16, int i17) {
        return com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c().b(i16, i17);
    }

    public int ga(int i16, int i17) {
        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c().getClass();
        n0 n0VarE = j0.f179380a.e(c0.c(i16, i17));
        if (n0VarE == null) {
            return 0;
        }
        return x8.O(n0VarE.field_fileVersion, 0);
    }

    public String ma(int i16, int i17) {
        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c().getClass();
        n0 n0VarE = j0.f179380a.e(c0.c(i16, i17));
        if (n0VarE != null) {
            return n0VarE.field_originalMd5;
        }
        m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "getOriginalMd5, %d.%d, get null info, return", Integer.valueOf(i16), Integer.valueOf(i17));
        return null;
    }

    public void sa(int i16, int i17, int i18) {
        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c().d(i16, i17, i18, true);
    }

    public void ya(int i16, int i17, int i18, boolean z16) {
        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c().d(i16, i17, i18, z16);
    }
}
