package mh4;

import com.tencent.mm.ui.oj;
import wq4.sv3;
import wq4.vx6;
import wq4.wx6;

/* loaded from: classes9.dex */
public class h1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305158d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305159e;

    /* renamed from: f, reason: collision with root package name */
    public wx6 f305160f;

    /* renamed from: g, reason: collision with root package name */
    public final l1 f305161g;

    public h1(l1 l1Var) {
        this.f305161g = l1Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 719;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmwebsearch";
        lVar.f66574a = new vx6();
        lVar.f66575b = new wx6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305159e = oVarA;
        vx6 vx6Var = (vx6) oVarA.f66620a.f66594a;
        vx6Var.f412942e = l1Var.f305195b;
        vx6Var.f412941d = l1Var.f305194a;
        vx6Var.f412944g = l1Var.f305197d;
        vx6Var.f412946i = l2.i();
        vx6Var.f412943f = l1Var.f305196c;
        int i16 = l1Var.H;
        vx6Var.f412945h = i16 == 0 ? com.tencent.mm.plugin.websearch.o1.a(0) : i16;
        vx6Var.f412947m = l1Var.f305198e;
        vx6Var.f412948n = l1Var.f305199f;
        vx6Var.f412949o = l1Var.f305200g;
        vx6Var.f412950p = l1Var.f305201h;
        vx6Var.f412951q = l1Var.f305202i;
        vx6Var.f412953s = l1Var.f305204k;
        vx6Var.f412952r = l1Var.f305203j;
        vx6Var.f412954t = l1Var.f305205l;
        vx6Var.f412957w = l1Var.f305208o;
        vx6Var.f412956v = l1Var.f305207n;
        vx6Var.f412958x = l1Var.f305209p;
        vx6Var.f412959y = l1Var.f305211r;
        vx6Var.A = l1Var.f305215v;
        vx6Var.F = oj.C() ? 1 : 0;
        vx6Var.G = l2.g();
        if (vx6Var.f412946i == null) {
            sv3 sv3Var = new sv3();
            vx6Var.f412946i = sv3Var;
            sv3Var.f410229n = !l2.j() ? 1 : 0;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305158d = u0Var;
        return dispatch(sVar, this.f305159e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 719;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneMMWebSearch", "onGYNetEnd errType:%s errCode:%s errMsg:%s", objArr);
        this.f305160f = (wx6) this.f305159e.f66621b.f66604a;
        com.tencent.mm.modelbase.u0 u0Var = this.f305158d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
