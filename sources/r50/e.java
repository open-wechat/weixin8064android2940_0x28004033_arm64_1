package r50;

import android.os.Build;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import dz0.xa;
import iw1.d0;
import iw1.e0;
import lz.h;
import o73.o;
import o73.r;
import rd5.t0;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class e extends w implements s50.f {
    public void aa(o oVar, int i16, long j16, String str) {
        m2.j("MicroMsg.NetSceneMultiMediaReport", "goto report, id:%d", Long.valueOf(j16));
        ((kz.a) ((h) n0.c(h.class))).aa();
        if (x8.P0(a3.f181960a)) {
            return;
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multi_media_report_open, 0) != 1) {
            m2.s("MicroMsg.NetSceneMultiMediaReport", "report switch close.", null);
            return;
        }
        if (!z.f182626k) {
            if (Build.VERSION.SDK_INT >= ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multi_media_report_filter_api, 29)) {
                String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multi_media_report_filter_brand, "", true);
                String str2 = Build.BRAND;
                if (!x8.K0(str2) && strFa.toLowerCase().contains(str2.toLowerCase())) {
                    m2.s("MicroMsg.NetSceneMultiMediaReport", "brand not allow report.", null);
                    return;
                }
            }
        }
        ke3.d dVar = (ke3.d) j1.s(ke3.d.class);
        if (dVar != null && ((xa) dVar).a()) {
            m2.s("MicroMsg.NetSceneMultiMediaReport", "gogcv disabled by memory degrade.", null);
            return;
        }
        ((t0) t0.f344539d).b(new r(j16, oVar, str, i16), "ginforeport");
    }
}
