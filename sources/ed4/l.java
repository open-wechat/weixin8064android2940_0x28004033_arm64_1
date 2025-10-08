package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.op6;

/* loaded from: classes10.dex */
public class l implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f220554d;

    public l(m mVar) {
        this.f220554d = mVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        nd4.d0.b("MicroMsg.Voip.GetRoomInfo", "Voip onSceneEnd type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
        if (i16 == 0 && i17 == 0) {
            op6 op6Var = (op6) this.f220554d.N();
            if (op6Var.BaseResponse.f403044d != 0 || yc4.v.fa().f166574a.i()) {
                return;
            }
            m2.j("MicroMsg.Voip.GetRoomInfo", "doTaskCallin in NetSceneVoipGetRoomInfo, roomid:%d, roomkey:%s, time:%d", Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406722f));
            yc4.v.fa().h(op6Var);
        }
    }
}
