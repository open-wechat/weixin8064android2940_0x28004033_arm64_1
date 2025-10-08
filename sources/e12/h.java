package e12;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.c9;
import com.tencent.mm.sdk.platformtools.m2;
import e41.n;
import wq4.b7;
import wq4.c7;

/* loaded from: classes2.dex */
public class h extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f217700d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f217701e;

    public h(String str) {
        l lVar = new l();
        lVar.f66574a = new b7();
        lVar.f66575b = new c7();
        lVar.f66576c = "/cgi-bin/micromsg-bin/androidfcmunreg";
        lVar.f66577d = n.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f217700d = oVarA;
        ((b7) oVarA.f66620a.f66594a).f395344d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f217701e = u0Var;
        return dispatch(sVar, this.f217700d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return c9.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.FCM.NetSceneFcmUnreg", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        this.f217701e.onSceneEnd(i17, i18, str, this);
    }
}
