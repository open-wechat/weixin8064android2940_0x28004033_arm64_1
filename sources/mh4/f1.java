package mh4;

import wq4.yd3;
import wq4.zd3;

/* loaded from: classes9.dex */
public class f1 extends a implements com.tencent.mm.network.l0 {

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305126i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305127m;

    /* renamed from: n, reason: collision with root package name */
    public zd3 f305128n;

    public f1(l1 l1Var) {
        this.f305005g = l1Var.f305218y;
        yd3 yd3Var = new yd3();
        yd3Var.f415119d = l1Var.f305199f;
        yd3Var.f415120e = l1Var.B;
        yd3Var.f415121f = com.tencent.mm.plugin.websearch.o1.a(0);
        Object[] objArr = {Integer.valueOf(l1Var.f305199f), l1Var.B};
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneGetSearchResult", "create NetSceneGetSearchResult scene:%s requestKey:%s", objArr);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1003;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/getsearchresult";
        lVar.f66574a = yd3Var;
        lVar.f66575b = new zd3();
        this.f305127m = lVar.a();
    }

    @Override // mh4.a
    public String K() {
        zd3 zd3Var = this.f305128n;
        if (zd3Var != null) {
            return zd3Var.f415947d;
        }
        return null;
    }

    @Override // mh4.a
    public int L() {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305126i = u0Var;
        return dispatch(sVar, this.f305127m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1003;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneGetSearchResult", "netId: %s errType:%s errCode:%s errMsg:%s", objArr);
        if (i17 == 0 && i18 == 0) {
            this.f305128n = (zd3) this.f305127m.f66621b.f66604a;
        }
        this.f305126i.onSceneEnd(i17, i18, str, this);
    }
}
