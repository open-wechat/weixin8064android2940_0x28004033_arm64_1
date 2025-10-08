package om1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.webview.s;
import com.tencent.mm.sdk.platformtools.m2;
import gm1.t0;
import wq4.e90;
import wq4.f90;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f320841d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f320842e;

    /* renamed from: f, reason: collision with root package name */
    public int f320843f;

    /* renamed from: g, reason: collision with root package name */
    public final String f320844g;

    public a(String str) {
        this.f320844g = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new e90();
        lVar.f66575b = new f90();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/card/delsharecard";
        lVar.f66577d = s.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f320841d = oVarA;
        ((e90) oVarA.f66620a.f66594a).f398046d = str;
        this.f320844g = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f320842e = u0Var;
        return dispatch(sVar, this.f320841d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return s.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneDelShareCard", "onGYNetEnd, cmdType = %d, errType = %d, errCode = %d", Integer.valueOf(s.CTRL_INDEX), Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            f90 f90Var = (f90) this.f320841d.f66621b.f66604a;
            m2.j("MicroMsg.NetSceneDelShareCard", "ret_code:" + f90Var.f398882d, null);
            int i19 = f90Var.f398882d;
            this.f320843f = i19;
            if (i19 == 0) {
                i iVarSa = t0.Sa();
                iVarSa.getClass();
                iVarSa.f320873d.i("ShareCardInfo", "delete from ShareCardInfo where card_id = '" + this.f320844g + "'");
            }
        }
        this.f320842e.onSceneEnd(i17, i18, str, this);
    }
}
