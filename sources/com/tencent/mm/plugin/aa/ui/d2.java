package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$AALaunchItemParcel;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$AAOperationInfoParcel;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$PfInfoParcel;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$SessionIdListParcel;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import wq4.k55;

/* loaded from: classes7.dex */
public class d2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ LaunchAABeforeUI f68408d;

    public d2(LaunchAABeforeUI launchAABeforeUI) {
        this.f68408d = launchAABeforeUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAABeforeUI", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (n1Var instanceof jz0.p) {
            LaunchAABeforeUI launchAABeforeUI = this.f68408d;
            Dialog dialog = launchAABeforeUI.f68294e;
            if (dialog != null) {
                dialog.dismiss();
            }
            if (i16 != 0 || i17 != 0) {
                LaunchAABeforeUI.F6(launchAABeforeUI, false);
                tw4.e1.S(launchAABeforeUI, str);
                launchAABeforeUI.finish();
                return;
            }
            k55 k55Var = ((jz0.p) n1Var).f284814s;
            if (k55Var == null) {
                k55Var = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAABeforeUI", "NetSceneNewAAQueryPFInfo retcode:%s retmsg:%s", Integer.valueOf(k55Var.f402910d), k55Var.f402911e);
            if (k55Var.f402910d != 0) {
                tw4.e1.x(launchAABeforeUI, x8.K0(k55Var.f402911e) ? launchAABeforeUI.getString(R.string.ga1) : k55Var.f402911e, "", launchAABeforeUI.getString(R.string.ga_), new c2(this));
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("enter_scene", 6);
            NetSceneNewAAQueryPFInfo$PfInfoParcel netSceneNewAAQueryPFInfo$PfInfoParcel = new NetSceneNewAAQueryPFInfo$PfInfoParcel();
            netSceneNewAAQueryPFInfo$PfInfoParcel.f68235d = k55Var.f402912f;
            netSceneNewAAQueryPFInfo$PfInfoParcel.f68236e = k55Var.f402913g;
            Iterator it = k55Var.f402914h.iterator();
            while (it.hasNext()) {
                wq4.o oVar = (wq4.o) it.next();
                NetSceneNewAAQueryPFInfo$AALaunchItemParcel netSceneNewAAQueryPFInfo$AALaunchItemParcel = new NetSceneNewAAQueryPFInfo$AALaunchItemParcel();
                netSceneNewAAQueryPFInfo$AALaunchItemParcel.f68226d = oVar.f406162d;
                netSceneNewAAQueryPFInfo$AALaunchItemParcel.f68227e = oVar.f406163e;
                netSceneNewAAQueryPFInfo$PfInfoParcel.f68237f.add(netSceneNewAAQueryPFInfo$AALaunchItemParcel);
            }
            netSceneNewAAQueryPFInfo$PfInfoParcel.f68238g = k55Var.f402915i;
            netSceneNewAAQueryPFInfo$PfInfoParcel.f68239h = k55Var.f402916m;
            if (k55Var.f402917n != null) {
                netSceneNewAAQueryPFInfo$PfInfoParcel.f68240i = new NetSceneNewAAQueryPFInfo$SessionIdListParcel();
                Iterator it5 = k55Var.f402917n.f408415d.iterator();
                while (it5.hasNext()) {
                    netSceneNewAAQueryPFInfo$PfInfoParcel.f68240i.f68244d.add((String) it5.next());
                }
                Iterator it6 = k55Var.f402917n.f408416e.iterator();
                while (it6.hasNext()) {
                    netSceneNewAAQueryPFInfo$PfInfoParcel.f68240i.f68245e.add((String) it6.next());
                }
            }
            netSceneNewAAQueryPFInfo$PfInfoParcel.f68241m = k55Var.f402918o;
            NetSceneNewAAQueryPFInfo$AAOperationInfoParcel netSceneNewAAQueryPFInfo$AAOperationInfoParcel = new NetSceneNewAAQueryPFInfo$AAOperationInfoParcel();
            netSceneNewAAQueryPFInfo$PfInfoParcel.f68242n = netSceneNewAAQueryPFInfo$AAOperationInfoParcel;
            wq4.q qVar = k55Var.f402919p;
            netSceneNewAAQueryPFInfo$AAOperationInfoParcel.f68228d = qVar.f407841d;
            netSceneNewAAQueryPFInfo$AAOperationInfoParcel.f68229e = qVar.f407842e;
            netSceneNewAAQueryPFInfo$AAOperationInfoParcel.f68230f = qVar.f407843f;
            netSceneNewAAQueryPFInfo$AAOperationInfoParcel.f68231g = qVar.f407844g;
            netSceneNewAAQueryPFInfo$AAOperationInfoParcel.f68232h = qVar.f407845h;
            netSceneNewAAQueryPFInfo$AAOperationInfoParcel.f68233i = qVar.f407846i;
            netSceneNewAAQueryPFInfo$AAOperationInfoParcel.f68234m = qVar.f407847m;
            netSceneNewAAQueryPFInfo$PfInfoParcel.f68243o = k55Var.f402920q;
            intent.putExtra("pfInfo", netSceneNewAAQueryPFInfo$PfInfoParcel);
            intent.putExtra("pfOrderNo", launchAABeforeUI.f68295f);
            wq4.q qVar2 = k55Var.f402919p;
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_AA_MAX_PAYER_NUM_INT, Integer.valueOf(qVar2.f407841d));
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_AA_MAX_RECEIVER_NUM_INT, Integer.valueOf(qVar2.f407842e));
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_AA_MAX_TOTAL_USER_NUM_INT, Integer.valueOf(qVar2.f407843f));
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_AA_MAX_TOTAL_AMOUNT_LONG, Long.valueOf(qVar2.f407844g));
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_AA_MAX_PER_AMOUNT_LONG, Long.valueOf(qVar2.f407845h));
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            oq4.l.j(launchAABeforeUI, "aa", ".ui.LaunchAAUI", intent, null);
            LaunchAABeforeUI.F6(launchAABeforeUI, false);
            launchAABeforeUI.finish();
        }
    }
}
