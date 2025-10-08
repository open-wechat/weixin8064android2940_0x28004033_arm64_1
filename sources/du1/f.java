package du1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.text.DecimalFormat;
import wq4.bg0;
import wq4.ja;
import wq4.ka;

/* loaded from: classes4.dex */
public class f extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216065d;

    /* renamed from: e */
    public u0 f216066e;

    /* renamed from: f */
    public final String f216067f;

    /* renamed from: g */
    public final bg0 f216068g;

    /* renamed from: h */
    public final int f216069h;

    /* renamed from: i */
    public final int f216070i;

    public f(String str, bg0 bg0Var, int i16, int i17) {
        this.f216069h = i16;
        this.f216070i = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ja();
        lVar.f66575b = new ka();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmaskforreward";
        lVar.f66577d = 830;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216065d = lVar.a();
        this.f216067f = str;
        this.f216068g = bg0Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216066e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216065d;
        ja jaVar = (ja) oVar.f66620a.f66594a;
        int i16 = this.f216069h;
        jaVar.f402193g = i16;
        int i17 = this.f216070i;
        jaVar.f402194h = i17;
        jaVar.f402190d = this.f216067f;
        bg0 bg0Var = new bg0();
        bg0 bg0Var2 = this.f216068g;
        bg0Var.f395538d = bg0Var2.f395538d;
        bg0Var.f395540f = bg0Var2.f395540f;
        try {
            bg0Var.f395539e = new DecimalFormat("0.00").format(Float.valueOf(bg0Var2.f395539e));
        } catch (Exception e16) {
            m2.n("MicroMsg.emoji.NetSceneAskForReward", e16, "format error %s", bg0Var2.f395539e);
            bg0Var.f395539e = "0.00";
        }
        m2.j("MicroMsg.emoji.NetSceneAskForReward", "doScene scene:%s, enterScene:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        jaVar.f402191e = bg0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 830;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f216066e.onSceneEnd(i17, i18, str, this);
    }
}
