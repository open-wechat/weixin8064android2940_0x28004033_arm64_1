package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes11.dex */
public class z implements u0 {
    public z(a0 a0Var) {
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        nd4.d0.a("MicroMsg.NetSceneVoipStatReport", "onSceneEnd type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
    }
}
