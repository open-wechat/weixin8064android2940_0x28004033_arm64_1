package jf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.d55;
import wq4.e55;

/* loaded from: classes2.dex */
public class q extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public e55 f279741d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279742e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f279743f;

    /* renamed from: g, reason: collision with root package name */
    public final String f279744g;

    public q(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new d55();
        lVar.f66575b = new e55();
        lVar.f66577d = 2710;
        lVar.f66576c = "/cgi-bin/mmpay-bin/mktqueryawardstatus";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279742e = oVarA;
        ((d55) oVarA.f66620a.f66594a).f397137d = str;
        this.f279744g = str2;
        m2.j("MicroMsg.NetSceneMtkQueryAwardStatus", "NetSceneMtkQueryAwardStatus, query_award_status_params: %s, activityId: %s", str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279743f = u0Var;
        return dispatch(sVar, this.f279742e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2710;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMtkQueryAwardStatus", "onGYNetEnd, netId: %s, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        e55 e55Var = (e55) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f279741d = e55Var;
        if (i17 == 0 || i18 == 0) {
            m2.j("MicroMsg.NetSceneMtkQueryAwardStatus", "ret_code: %s, ret_msg: %s", Integer.valueOf(e55Var.f397954d), this.f279741d.f397955e);
        }
        u0 u0Var = this.f279743f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
