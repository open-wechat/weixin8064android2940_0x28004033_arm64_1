package vf3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.finder.p0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.f56;
import wq4.g56;

/* loaded from: classes4.dex */
public class f extends n1 implements l0 {

    /* renamed from: d */
    public u0 f381398d;

    /* renamed from: e */
    public final o f381399e;

    public f(String str, boolean z16) {
        l lVar = new l();
        lVar.f66574a = new f56();
        lVar.f66575b = new g56();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/switchbrand";
        lVar.f66577d = p0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f381399e = oVarA;
        f56 f56Var = (f56) oVarA.f66620a.f66594a;
        f56Var.f398808d = str;
        f56Var.f398809e = z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f381398d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneSwitchBrand", "do scene", null);
        return dispatch(sVar, this.f381399e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return p0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f381398d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
