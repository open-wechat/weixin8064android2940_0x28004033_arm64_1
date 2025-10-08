package g32;

import wq4.kd;
import wq4.oh5;
import wq4.tx0;
import wq4.ux0;

/* loaded from: classes2.dex */
public final class e0 extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final String f235428m;

    public e0(String username, String clientId, String remoteUrl, String appId, String paramsJson) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(clientId, "clientId");
        kotlin.jvm.internal.o.g(remoteUrl, "remoteUrl");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(paramsJson, "paramsJson");
        this.f235428m = "Finder.CgiFinderFileDump";
        tx0 tx0Var = new tx0();
        tx0Var.set(0, username);
        tx0Var.set(1, clientId);
        tx0Var.set(2, remoteUrl);
        tx0Var.set(3, appId);
        tx0Var.set(4, paramsJson);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderFileDump", "CgiFinderFileDump clientId:".concat(clientId), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = tx0Var;
        ux0 ux0Var = new ux0();
        ux0Var.set(3, new kd());
        kd kdVar = (kd) ux0Var.getCustom(3);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ux0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderfiledump";
        lVar.f66577d = 4659;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ux0 resp = (ux0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235428m, "onCgiBack errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
    }
}
