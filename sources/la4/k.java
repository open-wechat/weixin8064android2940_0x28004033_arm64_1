package la4;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import du.e0;
import eu.l0;
import iw1.d0;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import tq4.lf;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f297031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f297032e;

    public k(o oVar, boolean z16, boolean z17) {
        this.f297031d = z16;
        this.f297032e = z17;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        boolean z16 = this.f297032e;
        boolean z17 = this.f297031d;
        if (z17) {
            try {
                g0.INSTANCE.idkeyStat(1429L, 38L, 1L, false);
                ((e0) ((l0) n0.c(l0.class))).getClass();
                fy2.f.h(261, 4);
            } catch (Exception e16) {
                m2.s("MicroMsg.Updater.PluginUpdater", "parse tabconfig failed: %s", e16.getMessage());
            }
        }
        JSONObject jSONObjectF = hy2.p.f(ly2.e.g(ly2.e.i(a3.f181960a)));
        if (jSONObjectF == null) {
            return;
        }
        String string = jSONObjectF.getString("clientVersion");
        String string2 = jSONObjectF.getString("cdnUrl");
        String string3 = jSONObjectF.getString("fileMd5");
        int i16 = jSONObjectF.getInt("fileSize");
        boolean z18 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_upgrade_force_stop_tinker_xpatch_update, 0) == 1;
        m2.j("MicroMsg.Updater.PluginUpdater", "checkMMdiffUpdatePatchPkgVersion, clientVersion = %s, cdnUrl = %s, fileMd5 = %s, fileSize = %s, onlyShowNewRedDot = %s, isForceStopTinkerXpatchMerge = %s.", string, string2, string3, Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(z18));
        if (z18) {
            return;
        }
        try {
            int i17 = jSONObjectF.getInt("packageType");
            if (!x8.K0(string) && !x8.K0(string2) && !x8.K0(string3) && i16 != 0) {
                int iE = hy2.p.e();
                int i18 = Integer.parseInt(string.substring(2), 16);
                int i19 = lf.f366626g;
                m2.j("MicroMsg.Updater.PluginUpdater", "xKeyTargetApk = %s, mmdiffTargetVersion = %s, currentApkClientVersionCode = %s, hasManualUpdaterTabRedDot = %s, packageType = %s.", Integer.valueOf(iE), Integer.valueOf(i18), Integer.valueOf(i19), Boolean.valueOf(((o) ((ma4.e) n0.c(ma4.e.class))).Pa()), Integer.valueOf(i17));
                if (i18 > i19 && i18 >= iE) {
                    if (z16) {
                        ((o) ((ma4.e) n0.c(ma4.e.class))).sb(i18);
                    }
                    if (z17) {
                        g0.INSTANCE.idkeyStat(1429L, 42L, 1L, false);
                        ((e0) ((l0) n0.c(l0.class))).getClass();
                        fy2.f.h(CdnLogic.kGroupNoticeCDNAppType, 4);
                    }
                    if (i17 == 2) {
                        o oVar = (o) ((ma4.e) n0.c(ma4.e.class));
                        oVar.getClass();
                        m2.j("MicroMsg.Updater.PluginUpdater", "autoCheckUpdate %s", 5);
                        j1.d().g(new iy2.e(oVar.Ma(), oVar.Na(), iy2.f.c(), true));
                    }
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().r(262145, false);
                    g0.INSTANCE.idkeyStat(1429L, 37L, 1L, false);
                }
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.Updater.PluginUpdater", "e = " + e17 + ", packageType = -1", null);
        }
    }
}
