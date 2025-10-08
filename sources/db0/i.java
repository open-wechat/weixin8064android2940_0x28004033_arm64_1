package db0;

import bb0.q;
import bv4.n0;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import hj1.n;
import hy2.p;
import la4.o;
import oa4.y;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class i implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException, NumberFormatException {
        if (n1Var instanceof y) {
            o oVar = (o) n0.c(o.class);
            r3 r3Var = oVar.f297043m;
            if (r3Var != null) {
                r3Var.dismiss();
                oVar.f297043m = null;
            }
            y yVar = (y) n1Var;
            if (yVar.f317592d == 4) {
                m2.j("MicroMsg.Updater.PluginUpdater", "is ConstantsUpdater.Source.Setting_check", null);
                return;
            }
            TinkerSyncResponse tinkerSyncResponse = (TinkerSyncResponse) yVar.f317596h;
            TinkerSyncResponse tinkerSyncResponseG = p.g();
            if (tinkerSyncResponseG != null && ((o) ((ma4.e) n0.c(ma4.e.class))).sa(tinkerSyncResponseG)) {
                m2.j("MicroMsg.Updater.PluginUpdater", "hardCodeMMdiffResponeForTest responseTmp is no null", null);
                tinkerSyncResponse = tinkerSyncResponseG;
            }
            ((q) ((cb0.o) n0.c(cb0.o.class))).getClass();
            n nVarH = p.h(tinkerSyncResponse, false);
            if ((nVarH instanceof TinkerSyncResponse) && ((o) ((ma4.e) n0.c(ma4.e.class))).sa(tinkerSyncResponseG)) {
                g0.INSTANCE.idkeyStat(1429L, 39L, 1L, false);
                m2.j("MicroMsg.Updater.PluginUpdater", "hardCodeXkeyMMdiffResponeForReddot responseTmp is no null", null);
                tinkerSyncResponse = (TinkerSyncResponse) nVarH;
            }
            ((o) n0.c(o.class)).Ka(tinkerSyncResponse, yVar.f317592d, false);
        }
    }
}
