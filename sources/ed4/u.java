package ed4;

import com.tencent.mm.modelbase.u0;
import nt0.w1;
import wq4.jq6;
import wq4.kq6;
import wq4.oh5;
import wq4.pq6;

/* loaded from: classes11.dex */
public class u extends e0 {

    /* renamed from: h */
    public final String f220560h = "MicroMsg.NetSceneVoipShutDown";

    public u(int i16, long j16, String str, int i17, int i18, int i19) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jq6();
        lVar.f66575b = new kq6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipshutdown";
        lVar.f66577d = e41.t.CTRL_INDEX;
        lVar.f66578e = 66;
        lVar.f66579f = 1000000066;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        jq6 jq6Var = (jq6) oVarA.f66620a.f66594a;
        jq6Var.f402630e = i16;
        jq6Var.f402631f = j16;
        jq6Var.f402629d = w1.s();
        jq6Var.f402634i = i19;
        jq6Var.f402635m = i17;
        jq6Var.f402636n = i18;
        pq6 pq6Var = new pq6();
        oh5 oh5Var = new oh5();
        oh5Var.c(str);
        pq6Var.f407577d = oh5Var;
        jq6Var.f402632g = pq6Var;
        jq6Var.f402633h = System.currentTimeMillis();
    }

    @Override // ed4.e0
    public u0 M() {
        return new t(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return e41.t.CTRL_INDEX;
    }
}
