package ed4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.w1;
import wq4.hp6;
import wq4.nh5;
import wq4.tq6;
import wq4.uq6;

/* loaded from: classes8.dex */
public class c0 extends e0 {
    public c0(int i16, hp6 hp6Var, byte[] bArr, long j16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tq6();
        lVar.f66575b = new uq6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipsync";
        lVar.f66577d = 174;
        lVar.f66578e = 62;
        lVar.f66579f = 1000000062;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        tq6 tq6Var = (tq6) oVarA.f66620a.f66594a;
        tq6Var.f410953e = i16;
        tq6Var.f410955g = hp6Var;
        tq6Var.f410956h = j16;
        tq6Var.f410952d = w1.s();
        tq6Var.f410957i = i17;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        tq6Var.f410954f = nh5Var;
        tq6Var.f410958m = System.currentTimeMillis();
        m2.j("MicroMsg.NetSceneVoipSync", "sync timestamp: " + tq6Var.f410958m, null);
    }

    @Override // ed4.e0
    public u0 M() {
        return new b0(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 174;
    }
}
