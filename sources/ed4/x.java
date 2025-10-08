package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.g1;
import wq4.oq6;

/* loaded from: classes13.dex */
public class x implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f220562d;

    public x(y yVar) {
        this.f220562d = yVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        y yVar = this.f220562d;
        nd4.d0.a("MicroMsg.NetSceneVoipSpeedTest", "onSceneEnd type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
        try {
            oq6 oq6Var = (oq6) yVar.N();
            if (oq6Var.f406745d != 0 && oq6Var.f406747f != 0) {
                g1 g1Var = yVar.f220548g;
                if (g1Var.f166467m != 1) {
                    nd4.d0.b("MicroMsg.NetSceneVoipSpeedTest", "onVoipSpeedTestResp: no need to do speed test, for mSpeedTestStatus = " + yVar.f220548g.f166467m);
                    return;
                } else {
                    g1Var.f166467m = 2;
                    g1Var.f166469o = oq6Var.f406746e;
                    g1Var.f166478x.d(oq6Var);
                    return;
                }
            }
            nd4.d0.b("MicroMsg.NetSceneVoipSpeedTest", "onVoipSpeedTestResp: no need to do speed test, svrCount = " + oq6Var.f406747f);
        } catch (Exception unused) {
            yVar.f220548g.f166467m = 0;
        }
    }
}
