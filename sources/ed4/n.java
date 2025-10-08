package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.l1;

/* loaded from: classes13.dex */
public class n implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f220555d;

    public n(o oVar) {
        this.f220555d = oVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        o oVar = this.f220555d;
        l1 l1Var = oVar.f220548g.f166478x.Q1;
        l1Var.getClass();
        l1Var.g((int) (System.currentTimeMillis() - l1Var.P));
        l1Var.P = 0L;
        if (i16 != 0) {
            if (i17 == 231 || i17 == 212 || i17 == 247) {
                nd4.d0.b(oVar.f220556h, "Voip heartbeat Failed, type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
                g1 g1Var = oVar.f220548g;
                l1 l1Var2 = g1Var.f166478x.Q1;
                l1Var2.f166663a = 111;
                l1Var2.f166665b = i17;
                l1Var2.f166682s = 2;
                g1Var.v(1, -9004, "", -1);
            }
        }
    }
}
