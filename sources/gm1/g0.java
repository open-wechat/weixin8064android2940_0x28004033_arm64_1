package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.c33;
import wq4.d33;

/* loaded from: classes13.dex */
public class g0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254415d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254416e;

    /* renamed from: f, reason: collision with root package name */
    public CardGiftInfo f254417f;

    public g0(int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c33();
        lVar.f66575b = new d33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcardgiftinfo";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254415d = oVarA;
        c33 c33Var = (c33) oVarA.f66620a.f66594a;
        c33Var.f396110d = i16;
        c33Var.f396111e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254416e = u0Var;
        return dispatch(sVar, this.f254415d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCardGiftInfo", "onGYNetEnd, errType = %d, errCode = %d ,errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            d33 d33Var = (d33) this.f254415d.f66621b.f66604a;
            CardGiftInfo cardGiftInfo = new CardGiftInfo();
            cardGiftInfo.f89277d = d33Var.f397014d;
            cardGiftInfo.f89278e = d33Var.f397015e;
            cardGiftInfo.f89279f = d33Var.f397016f;
            cardGiftInfo.f89280g = d33Var.f397017g;
            cardGiftInfo.f89281h = d33Var.f397018h;
            cardGiftInfo.f89282i = d33Var.f397019i;
            cardGiftInfo.f89283m = d33Var.f397020m;
            cardGiftInfo.f89284n = d33Var.f397021n;
            cardGiftInfo.f89286p = d33Var.f397023p;
            cardGiftInfo.f89285o = d33Var.f397022o;
            cardGiftInfo.f89288q = d33Var.f397024q;
            cardGiftInfo.f89289r = d33Var.f397025r;
            cardGiftInfo.f89290s = d33Var.f397026s;
            cardGiftInfo.f89291t = d33Var.f397027t;
            cardGiftInfo.f89292u = d33Var.f397028u;
            cardGiftInfo.f89293v = d33Var.f397033z;
            cardGiftInfo.f89294w = d33Var.f397029v;
            cardGiftInfo.f89295x = d33Var.f397030w;
            cardGiftInfo.f89297y = d33Var.f397031x;
            cardGiftInfo.f89298z = d33Var.f397032y;
            cardGiftInfo.A = d33Var.A;
            cardGiftInfo.B = d33Var.B;
            cardGiftInfo.C = d33Var.C;
            cardGiftInfo.D = d33Var.D;
            cardGiftInfo.E = d33Var.E;
            cardGiftInfo.F = d33Var.F;
            cardGiftInfo.G = d33Var.G;
            cardGiftInfo.H = d33Var.H;
            cardGiftInfo.I = d33Var.I;
            cardGiftInfo.f89276J = d33Var.f397013J;
            cardGiftInfo.K = d33Var.K;
            cardGiftInfo.L = d33Var.L;
            cardGiftInfo.R = d33Var.N;
            cardGiftInfo.S = d33Var.P;
            cardGiftInfo.T = d33Var.Q;
            cardGiftInfo.U = d33Var.R;
            cardGiftInfo.V = d33Var.S;
            cardGiftInfo.W = d33Var.T;
            cardGiftInfo.X = d33Var.U;
            cardGiftInfo.Y = d33Var.V;
            cardGiftInfo.f89287p0 = d33Var.X;
            cardGiftInfo.Z = d33Var.W;
            cardGiftInfo.f89296x0 = d33Var.Y;
            this.f254417f = cardGiftInfo;
            cardGiftInfo.toString();
        }
        this.f254416e.onSceneEnd(i17, i18, str, this);
    }
}
