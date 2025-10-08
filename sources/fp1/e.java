package fp1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.li5;
import wq4.mi5;

/* loaded from: classes2.dex */
public class e extends y0 {

    /* renamed from: r */
    public mi5 f232569r;

    public e(String str, int i16) {
        l lVar = new l();
        lVar.f66574a = new li5();
        lVar.f66575b = new mi5();
        lVar.f66577d = 2811;
        lVar.f66576c = "/cgi-bin/mmpay-bin/scanrewardmaterialcode";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        li5 li5Var = (li5) oVarA.f66620a.f66594a;
        li5Var.f404087d = str;
        li5Var.f404088e = i16;
        m2.j("MicroMsg.NetSceneQrRewardMaterial", "req url: %s, %s", str, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        mi5 mi5Var = (mi5) ((o) v0Var).f66621b.f66604a;
        this.f232569r = mi5Var;
        m2.j("MicroMsg.NetSceneQrRewardMaterial", "retcode: %s, retmsg: %s", Integer.valueOf(mi5Var.f404920d), this.f232569r.f404921e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        mi5 mi5Var = (mi5) ((o) v0Var).f66621b.f66604a;
        this.f200671f = mi5Var.f404920d;
        this.f200673h = mi5Var.f404921e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2811;
    }
}
