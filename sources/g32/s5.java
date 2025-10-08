package g32;

import java.util.List;
import wq4.i51;
import wq4.j51;

/* loaded from: classes2.dex */
public final class s5 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f235714d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235715e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235716f;

    /* renamed from: g, reason: collision with root package name */
    public final List f235717g;

    public s5(List urlList) {
        kotlin.jvm.internal.o.g(urlList, "urlList");
        this.f235714d = "Finder.NetSceneFinderGetUser";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        i51 i51Var = new i51();
        i51Var.getList(1).addAll(urlList);
        j51 j51Var = new j51();
        lVar.f66574a = i51Var;
        lVar.f66575b = j51Var;
        lVar.f66577d = 3512;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetuser";
        this.f235715e = lVar.a();
        this.f235717g = urlList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235716f = u0Var;
        return dispatch(sVar, this.f235715e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3512;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235714d, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235716f;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
