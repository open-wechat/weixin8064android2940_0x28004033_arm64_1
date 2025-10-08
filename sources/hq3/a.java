package hq3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.x1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.qq;
import wq4.rq;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public u0 f264344d;

    /* renamed from: e */
    public final o f264345e;

    public a(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qq();
        lVar.f66575b = new rq();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/card/cancelshakecard";
        lVar.f66577d = x1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f264345e = oVarA;
        qq qqVar = (qq) oVarA.f66620a.f66594a;
        qqVar.f408435d = str;
        qqVar.f408436e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f264344d = u0Var;
        return dispatch(sVar, this.f264345e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return x1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCancelShakeCard", "onGYNetEnd, getType = 1252 errType = " + i17 + " errCode = " + i18, null);
        this.f264344d.onSceneEnd(i17, i18, str, this);
    }
}
