package vf3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.w0;
import wq4.wa3;
import wq4.xa3;

/* loaded from: classes7.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f381386d;

    /* renamed from: e, reason: collision with root package name */
    public final o f381387e;

    /* renamed from: f, reason: collision with root package name */
    public xa3 f381388f;

    /* renamed from: g, reason: collision with root package name */
    public String f381389g;

    public a(String str, String str2, String str3, String str4) {
        m2.j("MicroMsg.NetSceneGetOpenUrl", "NetSceneGetOpenUrl username:%s ticket:%s climsgid:%s content:%s ", str, str2, str3, x8.G1(str4));
        l lVar = new l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenurl";
        lVar.f66577d = 913;
        lVar.f66574a = new wa3();
        lVar.f66575b = new xa3();
        o oVarA = lVar.a();
        this.f381387e = oVarA;
        wa3 wa3Var = (wa3) oVarA.f66620a.f66594a;
        wa3Var.f413236d = 1;
        w0 w0Var = new w0();
        w0Var.f413025d = str;
        w0Var.f413026e = str2;
        w0Var.f413027f = str3;
        w0Var.f413028g = str4;
        wa3Var.f413237e = w0Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f381386d = u0Var;
        return dispatch(sVar, this.f381387e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 913;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f381386d.onSceneEnd(i17, i18, str, this);
        this.f381389g = str;
    }
}
