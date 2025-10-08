package mh4;

import wq4.vx6;
import wq4.wx6;

/* loaded from: classes9.dex */
public class e1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f305120d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f305121e;

    /* renamed from: f */
    public wx6 f305122f;

    /* renamed from: g */
    public final l1 f305123g;

    public e1(l1 l1Var) {
        this.f305123g = l1Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4384;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/emojichatsearch";
        lVar.f66574a = new vx6();
        lVar.f66575b = new wx6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305121e = oVarA;
        l1Var.a((vx6) oVarA.f66620a.f66594a, 10, l2.i(), l2.g());
        e2.g(4, l1Var.f305199f, l1Var.f305215v, l1Var.f305216w, l1Var.f305200g, l1Var.f305196c, l1Var.f305194a == 1, l1Var.f305218y, true, l1Var.f305195b, "", l1Var.f305197d);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305120d = u0Var;
        return dispatch(sVar, this.f305121e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4384;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneEmojiSearch", "onGYNetEnd errType:%s errCode:%s errMsg:%s", objArr);
        wx6 wx6Var = (wx6) this.f305121e.f66621b.f66604a;
        this.f305122f = wx6Var;
        l1 l1Var = this.f305123g;
        if (i17 != 0 || i18 != 0) {
            e2.d(l1Var.f305199f, l1Var.f305215v, l1Var.f305216w, l1Var.f305200g, l1Var.f305196c, l1Var.f305194a == 1, l1Var.f305218y, false, l1Var.f305195b, l1Var.f305197d);
        } else if (wx6Var != null) {
            e2.d(l1Var.f305199f, l1Var.f305215v, l1Var.f305216w, l1Var.f305200g, l1Var.f305196c, l1Var.f305194a == 1, l1Var.f305218y, true, l1Var.f305195b, l1Var.f305197d);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f305120d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
