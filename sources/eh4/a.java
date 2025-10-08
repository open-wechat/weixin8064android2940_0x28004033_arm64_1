package eh4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.yl3;
import wq4.zl3;

/* loaded from: classes8.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f221341d;

    /* renamed from: e, reason: collision with root package name */
    public final o f221342e;

    /* renamed from: f, reason: collision with root package name */
    public final String f221343f;

    /* renamed from: g, reason: collision with root package name */
    public final String f221344g;

    public a(String str, String str2) {
        this.f221343f = str;
        this.f221344g = str2;
        l lVar = new l();
        lVar.f66577d = x31.b.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/device/register";
        lVar.f66574a = new yl3();
        lVar.f66575b = new zl3();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f221342e = oVarA;
        yl3 yl3Var = (yl3) oVarA.f66620a.f66594a;
        yl3Var.f415314e = new g(str.getBytes());
        yl3Var.f415313d = new g(str2.getBytes());
        yl3Var.f415315f = new g("5".getBytes());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f221341d = u0Var;
        return dispatch(sVar, this.f221342e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return x31.b.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Wear.NetSceneBizDeviceAuth", "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + str, null);
        this.f221341d.onSceneEnd(i17, i18, str, this);
    }
}
