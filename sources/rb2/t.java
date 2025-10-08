package rb2;

import com.tencent.mm.storage.y2;
import md2.j4;
import wq4.a21;
import wq4.b21;
import wq4.gx3;
import wq4.jp1;
import wq4.kd;
import wq4.oh5;
import wq4.uz1;
import wq4.z11;

/* loaded from: classes.dex */
public final class t extends y {

    /* renamed from: u */
    public final String f344053u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(long j16, int i16, String exportId, gx3 gx3Var, b21 b21Var, s sVar) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(exportId, "exportId");
        this.f344053u = "Finder.CgiFinderGetLiveInfo";
        z11 z11Var = new z11();
        z11Var.set(1, Long.valueOf(j16));
        z11Var.set(2, np2.c.f(this.f338750n));
        z11Var.set(5, j4.d(j4.f304079a, null, null, 3, null));
        z11Var.set(3, Integer.valueOf(i16));
        z11Var.set(4, exportId);
        z11Var.set(6, gx3Var);
        z11Var.set(8, b21Var);
        StringBuilder sb6 = new StringBuilder("get live info scene=");
        sb6.append(i16);
        sb6.append(", liveId=");
        sb6.append(j16);
        sb6.append(", notificationInfo:");
        sb6.append(b21Var != null ? Integer.valueOf(b21Var.getInteger(1)) : null);
        sb6.append(',');
        sb6.append(b21Var != null ? Integer.valueOf(b21Var.getInteger(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetLiveInfo", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = z11Var;
        a21 a21Var = new a21();
        a21Var.set(0, new kd());
        kd kdVar = (kd) a21Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = a21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetliveinfo";
        lVar.f66577d = 3861;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        String string;
        uz1 uz1Var;
        a21 resp = (a21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f344053u;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "get live info:" + ah0.b0.g(resp), null);
            jp1 jp1Var = (jp1) resp.getCustom(1);
            if (jp1Var == null || (uz1Var = (uz1) jp1Var.getCustom(44)) == null || (string = uz1Var.getString(9)) == null) {
                string = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "[saveReplayGuidePageUrl] url = ".concat(string), null);
            rg0.j1.u().d().x(y2.USERINFO_FINDER_LIVE_REPLAY_GUIDE_URL_STRING_SYNC, string);
        }
    }
}
