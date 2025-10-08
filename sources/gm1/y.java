package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a1;
import wq4.x0;
import wq4.y0;
import wq4.z0;

/* loaded from: classes13.dex */
public class y extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254549d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254550e;

    /* renamed from: f */
    public CardGiftInfo f254551f;

    public y(int i16, String str, String str2, Boolean bool) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x0();
        lVar.f66575b = new y0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/acceptgiftcard";
        lVar.f66577d = 1136;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254549d = oVarA;
        x0 x0Var = (x0) oVarA.f66620a.f66594a;
        x0Var.f413878d = i16;
        x0Var.f413879e = str;
        x0Var.f413880f = str2;
        x0Var.f413881g = bool.booleanValue();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254550e = u0Var;
        return dispatch(sVar, this.f254549d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1136;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneAcceptGiftCard", "onGYNetEnd, errType = %d, errCode = %d ,errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            y0 y0Var = (y0) this.f254549d.f66621b.f66604a;
            CardGiftInfo cardGiftInfo = new CardGiftInfo();
            cardGiftInfo.f89277d = y0Var.f414783d;
            cardGiftInfo.f89278e = y0Var.f414784e;
            cardGiftInfo.f89279f = y0Var.f414785f;
            cardGiftInfo.f89280g = y0Var.f414786g;
            cardGiftInfo.f89281h = y0Var.f414787h;
            cardGiftInfo.f89282i = y0Var.f414788i;
            cardGiftInfo.f89283m = y0Var.f414789m;
            cardGiftInfo.f89284n = y0Var.f414790n;
            cardGiftInfo.f89286p = y0Var.f414792p;
            cardGiftInfo.f89285o = y0Var.f414791o;
            cardGiftInfo.f89288q = y0Var.f414794q;
            cardGiftInfo.f89289r = y0Var.f414795r;
            cardGiftInfo.f89290s = y0Var.f414796s;
            cardGiftInfo.f89291t = y0Var.f414797t;
            cardGiftInfo.f89292u = y0Var.f414798u;
            cardGiftInfo.f89293v = y0Var.f414804z;
            cardGiftInfo.f89294w = y0Var.f414799v;
            cardGiftInfo.f89295x = y0Var.f414800w;
            cardGiftInfo.f89297y = y0Var.f414801x;
            cardGiftInfo.f89298z = y0Var.f414803y;
            cardGiftInfo.A = y0Var.A;
            cardGiftInfo.B = y0Var.B;
            cardGiftInfo.C = y0Var.C;
            cardGiftInfo.D = y0Var.D;
            cardGiftInfo.E = y0Var.E;
            cardGiftInfo.F = y0Var.F;
            cardGiftInfo.G = y0Var.G;
            cardGiftInfo.H = y0Var.H;
            cardGiftInfo.I = y0Var.I;
            cardGiftInfo.f89276J = y0Var.f414782J;
            cardGiftInfo.K = y0Var.K;
            cardGiftInfo.L = y0Var.L;
            Iterator it = y0Var.M.iterator();
            while (it.hasNext()) {
                z0 z0Var = (z0) it.next();
                LinkedList linkedList = cardGiftInfo.M;
                CardGiftInfo.AcceptedCardItem acceptedCardItem = new CardGiftInfo.AcceptedCardItem();
                acceptedCardItem.f89300e = z0Var.f415670e;
                acceptedCardItem.f89299d = z0Var.f415669d;
                linkedList.add(acceptedCardItem);
            }
            Iterator it5 = y0Var.N.iterator();
            while (it5.hasNext()) {
                a1 a1Var = (a1) it5.next();
                LinkedList linkedList2 = cardGiftInfo.N;
                CardGiftInfo.AccepterItem accepterItem = new CardGiftInfo.AccepterItem();
                accepterItem.f89302e = a1Var.f394352e;
                accepterItem.f89301d = a1Var.f394351d;
                accepterItem.f89304g = a1Var.f394354g;
                accepterItem.f89303f = a1Var.f394353f;
                linkedList2.add(accepterItem);
            }
            cardGiftInfo.P = y0Var.P;
            cardGiftInfo.Q = y0Var.Q;
            cardGiftInfo.R = y0Var.R;
            cardGiftInfo.S = y0Var.S;
            cardGiftInfo.T = y0Var.T;
            cardGiftInfo.U = y0Var.U;
            cardGiftInfo.V = y0Var.V;
            cardGiftInfo.W = y0Var.W;
            cardGiftInfo.X = y0Var.X;
            cardGiftInfo.Y = y0Var.Y;
            cardGiftInfo.f89287p0 = y0Var.f414793p0;
            cardGiftInfo.Z = y0Var.Z;
            cardGiftInfo.f89296x0 = y0Var.f414802x0;
            this.f254551f = cardGiftInfo;
            cardGiftInfo.toString();
        }
        this.f254550e.onSceneEnd(i17, i18, str, this);
    }
}
