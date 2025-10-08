package vf3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import p61.t;
import wq4.ip5;
import wq4.jp5;

/* loaded from: classes4.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f381396d;

    /* renamed from: e, reason: collision with root package name */
    public final o f381397e;

    public e(String str, int i16, int i17) {
        l lVar = new l();
        lVar.f66574a = new ip5();
        lVar.f66575b = new jp5();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/setbrandflag";
        lVar.f66577d = t.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f381397e = oVarA;
        ip5 ip5Var = (ip5) oVarA.f66620a.f66594a;
        ip5Var.f401798d = str;
        ip5Var.f401799e = i16;
        ip5Var.f401800f = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f381396d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneSetBrandFlag", "do scene", null);
        return dispatch(sVar, this.f381397e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return t.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f381396d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
