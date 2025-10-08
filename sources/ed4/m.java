package ed4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.np6;
import wq4.op6;

/* loaded from: classes10.dex */
public class m extends e0 {
    public m(int i16, long j16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new np6();
        lVar.f66575b = new op6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipgetroominfo";
        lVar.f66577d = 303;
        lVar.f66578e = 119;
        lVar.f66579f = 1000000119;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        np6 np6Var = (np6) oVarA.f66620a.f66594a;
        np6Var.f405906d = i16;
        np6Var.f405907e = j16;
        np6Var.f405908f = str;
        np6Var.f405909g = 1;
        np6Var.f405910h = System.currentTimeMillis();
    }

    @Override // ed4.e0
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            m2.j("MicroMsg.Voip.GetRoomInfo", "Get RoomInfo error", null);
            return;
        }
        op6 op6Var = (op6) N();
        if (op6Var != null) {
            m2.j("MicroMsg.Voip.GetRoomInfo", "roomId:%d, roomKey:%s, memberCount:%d, inviteType:%d", Integer.valueOf(op6Var.f406720d), Long.valueOf(op6Var.f406721e), Integer.valueOf(op6Var.f406723g), Integer.valueOf(op6Var.f406726m));
        }
    }

    @Override // ed4.e0
    public u0 M() {
        return new l(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 303;
    }
}
