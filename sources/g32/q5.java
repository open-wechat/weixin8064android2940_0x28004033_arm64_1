package g32;

import com.tencent.maas.MJMaasVersion;
import wq4.qe3;
import wq4.re3;

/* loaded from: classes2.dex */
public final class q5 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235657d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235658e;

    public q5(String shortUrl) {
        kotlin.jvm.internal.o.g(shortUrl, "shortUrl");
        qe3 qe3Var = new qe3();
        qe3Var.set(1, i4.f235504a.a(6963));
        qe3Var.set(6, shortUrl);
        qe3Var.set(3, 3);
        qe3Var.set(5, 11);
        qe3Var.set(4, Integer.valueOf(MJMaasVersion.VERSION_NUMBER_INT_VALUE));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = qe3Var;
        lVar.f66577d = 6963;
        lVar.f66575b = new re3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findertemplategetspecific";
        this.f235657d = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetSpecificTemplate", "[init] shortUrl:".concat(shortUrl), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235658e = u0Var;
        return dispatch(sVar, this.f235657d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6963;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneFinderGetSpecificTemplate", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235658e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
