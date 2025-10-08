package mh4;

import java.util.List;
import wq4.sx6;
import wq4.tx6;

/* loaded from: classes8.dex */
public class s1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f305286d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f305287e;

    /* renamed from: f, reason: collision with root package name */
    public final sx6 f305288f;

    /* renamed from: g, reason: collision with root package name */
    public tx6 f305289g;

    public s1(List list, int i16, long j16, List list2) {
        this.f305288f = new sx6();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1948;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/websearchconfig";
        lVar.f66574a = new sx6();
        lVar.f66575b = new tx6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f305287e = oVarA;
        sx6 sx6Var = (sx6) oVarA.f66620a.f66594a;
        this.f305288f = sx6Var;
        sx6Var.f410271e = com.tencent.mm.plugin.websearch.o1.a(0);
        sx6Var.f410272f = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        sx6Var.f410275i = com.tencent.mm.plugin.websearch.o1.b();
        sx6Var.f410276m = l2.i();
        sx6Var.f410278o = l2.g();
        if (list != null) {
            sx6Var.f410270d.addAll(list);
        }
        sx6Var.f410273g = i16;
        sx6Var.f410274h = j16;
        if (list2 != null) {
            sx6Var.f410277n.addAll(list2);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f305286d = u0Var;
        return dispatch(sVar, this.f305287e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1948;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.NetSceneWebSearchConfig", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f305286d.onSceneEnd(i17, i18, str, this);
            return;
        }
        tx6 tx6Var = (tx6) this.f305287e.f66621b.f66604a;
        this.f305289g = tx6Var;
        if (tx6Var != null) {
            String str2 = tx6Var.f411145d;
        }
        this.f305286d.onSceneEnd(i17, i18, str, this);
    }
}
