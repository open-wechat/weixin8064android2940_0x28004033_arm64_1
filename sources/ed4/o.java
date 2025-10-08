package ed4;

import com.tencent.mm.modelbase.u0;
import wq4.pp6;
import wq4.qp6;

/* loaded from: classes8.dex */
public class o extends e0 {

    /* renamed from: h */
    public final String f220556h = "MicroMsg.NetSceneVoipHeartBeat";

    public o(int i16, long j16, int i17, int i18, int i19) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pp6();
        lVar.f66575b = new qp6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipheartbeat";
        lVar.f66577d = 178;
        lVar.f66578e = 81;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        pp6 pp6Var = (pp6) oVarA.f66620a.f66594a;
        pp6Var.f407558d = i16;
        pp6Var.f407559e = j16;
        pp6Var.f407561g = System.currentTimeMillis();
        pp6Var.f407562h = i17;
        pp6Var.f407563i = i18;
        pp6Var.f407564m = i19;
        nd4.d0.a("MicroMsg.NetSceneVoipHeartBeat", "send VoipHeartBeatReq audioDeviceOccupiedStatus: " + i18 + " channelSecondsNoData: " + i19);
    }

    @Override // ed4.e0
    public u0 M() {
        return new n(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 178;
    }
}
