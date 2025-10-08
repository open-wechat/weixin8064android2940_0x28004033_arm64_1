package ae4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.share.g;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.so6;
import wq4.to6;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f2744d;

    /* renamed from: e, reason: collision with root package name */
    public final o f2745e;

    public b(long j16, long j17) {
        l lVar = new l();
        lVar.f66574a = new so6();
        lVar.f66575b = new to6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/csvoipheartbeat";
        lVar.f66577d = g.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f2745e = oVarA;
        so6 so6Var = (so6) oVarA.f66620a.f66594a;
        so6Var.f410054d = j16;
        so6Var.f410055e = j17;
        so6Var.f410056f = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f2744d = u0Var;
        return dispatch(sVar, this.f2745e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return g.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneVoipCSHeartBeat", "onGYNetEnd, errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f2744d.onSceneEnd(i17, i18, str, this);
    }
}
