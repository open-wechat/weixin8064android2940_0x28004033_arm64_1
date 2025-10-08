package us1;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import hx.k1;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class j0 implements k1 {
    @Override // hx.k1
    public void P(int i16, long j16) {
        os1.a aVarD;
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || !aVarC.field_fromDownloadApp) {
            return;
        }
        LinkedList linkedList = com.tencent.mm.plugin.downloader_app.model.k0.f91919v;
        com.tencent.mm.plugin.downloader_app.model.k0 k0Var = com.tencent.mm.plugin.downloader_app.model.i0.f91916a;
        String str = aVarC.field_appId;
        LinkedList linkedList2 = k0Var.f91920n;
        if (i16 != 1 && i16 != 7) {
            if (i16 != 6) {
                if (i16 == 5) {
                    k0Var.i2(str, true);
                    return;
                } else {
                    k0Var.i2(str, false);
                    return;
                }
            }
            if (k0Var.f91922p) {
                return;
            }
            if (!linkedList2.contains(str)) {
                linkedList2.add(str);
            }
            k0Var.Z1(k0Var.f91926t);
            m2.j("MicroMsg.GameDownloadFloatBallHelper", "onProgressChanged, isInDownloadMainUI:%s", Boolean.valueOf(k0Var.f91926t));
            if (ji1.q.b() && !k0Var.B1()) {
                int i17 = k0Var.f87720d.H;
                Boolean bool = ji1.w.f280213a;
                k0Var.d2(i17 | 16);
                k0Var.c1();
                k0Var.l2();
            }
            k0Var.k2();
            return;
        }
        m2.j("MicroMsg.GameDownloadFloatBallHelper", "onTaskStart", null);
        k0Var.j2(false);
        k0Var.f91922p = false;
        if (!linkedList2.contains(str)) {
            linkedList2.add(str);
        }
        LinkedList linkedList3 = k0Var.f91921o;
        if (!linkedList3.contains(str) && (aVarD = m0.d(str)) != null && (aVarD.field_autoDownload || aVarD.field_reserveInWifi)) {
            linkedList3.add(str);
        }
        m2.j("MicroMsg.GameDownloadFloatBallHelper", "onTaskStart, isInDownloadMainUI:%s", Boolean.valueOf(k0Var.f91926t));
        if (!k0Var.B1()) {
            m2.j("MicroMsg.GameDownloadFloatBallHelper", "addCurrentBall", null);
            if (((g70.f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a) || !linkedList3.contains(str)) {
                int i18 = k0Var.f87720d.H;
                Boolean bool2 = ji1.w.f280213a;
                k0Var.d2(i18 | 16);
                k0Var.c1();
            }
        }
        k0Var.Z1(k0Var.f91926t);
        k0Var.k2();
        k0Var.l2();
        com.tencent.mm.game.report.l.c(a3.f181960a, 34, 3402, 0, 1, 0, k0Var.h2());
    }
}
