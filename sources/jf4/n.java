package jf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.f13;
import wq4.g13;

/* loaded from: classes5.dex */
public class n extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public g13 f279729d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279730e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f279731f;

    /* renamed from: g, reason: collision with root package name */
    public final long f279732g;

    public n(String str, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new f13();
        lVar.f66575b = new g13();
        lVar.f66576c = "/cgi-bin/mmpay-bin/mktgetaward";
        lVar.f66577d = 2948;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279730e = oVarA;
        ((f13) oVarA.f66620a.f66594a).f398696d = str;
        this.f279732g = j16;
        m2.j("MicroMsg.NetSceneMktGetAward", "NetSceneMktGetAward, get_award_params: %s, activityId: %s", str, Long.valueOf(j16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279731f = u0Var;
        return dispatch(sVar, this.f279730e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2948;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMktGetAward", "onGYNetEnd, netId: %s, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        g13 g13Var = (g13) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f279729d = g13Var;
        if (i17 == 0 || i18 == 0) {
            Integer numValueOf = Integer.valueOf(g13Var.f399557d);
            g13 g13Var2 = this.f279729d;
            String str2 = g13Var2.f399558e;
            Integer numValueOf2 = Integer.valueOf(g13Var2.f399559f);
            g13 g13Var3 = this.f279729d;
            m2.j("MicroMsg.NetSceneMktGetAward", "ret_code: %s, ret_msg: %s, result_code: %s, alert_wording: %s, btn_wording: %s", numValueOf, str2, numValueOf2, g13Var3.f399560g, g13Var3.f399561h);
        }
        u0 u0Var = this.f279731f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
