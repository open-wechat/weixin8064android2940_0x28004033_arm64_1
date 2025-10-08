package ed4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.lp6;
import wq4.mp6;
import wq4.nh5;

/* loaded from: classes10.dex */
public class k extends e0 {
    public k(int i16, long j16, int i17, int i18, int i19, int i26, int i27, byte[] bArr, int i28) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new lp6();
        lVar.f66575b = new mp6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipDoubleLinkSwitch";
        lVar.f66577d = mc.CTRL_INDEX;
        lVar.f66578e = mc.CTRL_INDEX;
        lVar.f66579f = 1000000249;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        lp6 lp6Var = (lp6) oVarA.f66620a.f66594a;
        lp6Var.f404304d = i16;
        lp6Var.f404305e = j16;
        lp6Var.f404306f = i17;
        lp6Var.f404307g = i18;
        lp6Var.f404308h = i19;
        lp6Var.f404309i = i26;
        lp6Var.f404310m = i27;
        lp6Var.f404311n = 1;
        nh5 nh5Var = new nh5();
        com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(bArr, 0, i28);
        nh5Var.c(gVar);
        nh5Var.f405658d = gVar.f181696a.length;
        nh5Var.f405659e = true;
        lp6Var.f404312o = nh5Var;
    }

    @Override // ed4.e0
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            m2.j("MicroMsg.Voip.DoubleLinkSwitch", "double link switch error", null);
            return;
        }
        mp6 mp6Var = (mp6) N();
        if (mp6Var != null) {
            m2.j("MicroMsg.Voip.DoubleLinkSwitch", "roomId:%d, roomKey:%s, member:%d", Integer.valueOf(mp6Var.f405095d), Long.valueOf(mp6Var.f405096e), Integer.valueOf(mp6Var.f405097f));
        }
    }

    @Override // ed4.e0
    public u0 M() {
        return new j(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return mc.CTRL_INDEX;
    }
}
