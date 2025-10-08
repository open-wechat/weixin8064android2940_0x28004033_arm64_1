package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.g1;
import wq4.mp6;

/* loaded from: classes10.dex */
public class j implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f220553d;

    public j(k kVar) {
        this.f220553d = kVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        StringBuilder sb6 = new StringBuilder("double link switch response:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(" status:");
        k kVar = this.f220553d;
        sb6.append(kVar.f220548g.f166454a);
        nd4.d0.c("MicroMsg.Voip.DoubleLinkSwitch", sb6.toString());
        if (i17 != 0) {
            nd4.d0.b("MicroMsg.Voip.DoubleLinkSwitch", " double link switch  response with error code:" + i17);
            return;
        }
        mp6 mp6Var = (mp6) kVar.N();
        g1 g1Var = kVar.f220548g;
        int i18 = mp6Var.f405098g;
        g1Var.f166472r = i18;
        if (i18 == 0) {
            return;
        }
        if (g1Var.f166478x.doubleLinkSwitch(mp6Var.f405099h) == 0) {
            int i19 = mp6Var.f405099h;
            if (1 == i19) {
                kVar.f220548g.f166478x.f166801f1++;
            } else if (2 == i19) {
                kVar.f220548g.f166478x.f166804g1++;
            }
        }
        nd4.d0.c("MicroMsg.Voip.DoubleLinkSwitch", "zhengxue[DOUBLELINK]room " + mp6Var.f405095d + " member " + mp6Var.f405097f + " key " + mp6Var.f405096e + "report flag " + mp6Var.f405098g + "switch to link type " + mp6Var.f405099h + "doubleLinkSwitchReportStatus " + kVar.f220548g.f166472r + "mDoubleLinkSwitchSucToDirectCnt" + kVar.f220548g.f166478x.f166801f1 + "mDoubleLinkSwitchSucToRelayCnt" + kVar.f220548g.f166478x.f166804g1);
    }
}
