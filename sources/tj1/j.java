package tj1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.iam.biz.u;
import wq4.q23;
import wq4.r23;

/* loaded from: classes4.dex */
public final class j extends n1 implements l0 {

    /* renamed from: d */
    public final o f364965d;

    /* renamed from: e */
    public u0 f364966e;

    public j(String str) {
        q23 q23Var = new q23();
        String strC = u.f203017b.c();
        kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
        q23Var.f407958d = strC;
        q23Var.f407959e = 20;
        q23Var.f407960f = str;
        l lVar = new l();
        lVar.f66577d = 25742;
        lVar.f66574a = q23Var;
        lVar.f66575b = new r23();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mp/getblacklist";
        this.f364965d = lVar.a();
        m2.j("BizFans.NetSceneBizFansGetBlackList", "NetSceneBizFansGetBlackList", null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f364966e = u0Var;
        return dispatch(sVar, this.f364965d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 25742;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("BizFans.NetSceneBizFansGetBlackList", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        u0 u0Var = this.f364966e;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
