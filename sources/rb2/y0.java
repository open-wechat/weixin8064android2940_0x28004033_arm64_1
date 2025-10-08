package rb2;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import g32.i4;
import java.util.List;
import qb2.nc;
import wq4.al2;
import wq4.ao1;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.zn1;
import zd2.c6;

/* loaded from: classes.dex */
public final class y0 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f344079u;

    /* renamed from: v, reason: collision with root package name */
    public final zn1 f344080v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(long j16, long j17, String anchorUsername, byte[] bArr, int i16, String username, String requestId, String str, com.tencent.mm.protobuf.g gVar, int i17, al2 al2Var, String str2, int i18, kotlin.jvm.internal.i iVar) {
        String str3;
        super(null, 1, null);
        byte[] bArr2 = (i18 & 8) != 0 ? null : bArr;
        String str4 = (i18 & 128) != 0 ? null : str;
        com.tencent.mm.protobuf.g gVar2 = (i18 & 256) != 0 ? null : gVar;
        String str5 = (i18 & 2048) != 0 ? null : str2;
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        this.f344079u = "Finder.CgiFinderLiveGetShoppingShelf";
        zn1 zn1Var = new zn1();
        this.f344080v = zn1Var;
        zn1Var.set(3, Long.valueOf(j16));
        zn1Var.set(2, Long.valueOf(j17));
        zn1Var.set(5, anchorUsername);
        zn1Var.set(6, Integer.valueOf(i16));
        zn1Var.set(7, username);
        zn1Var.set(4, com.tencent.mm.protobuf.g.b(bArr2));
        i4 i4Var = i4.f235504a;
        zn1Var.set(1, i4Var.a(4049));
        zn1Var.set(8, requestId);
        zn1Var.set(9, str4);
        zn1Var.set(16, gVar2);
        zn1Var.set(10, Integer.valueOf(i17));
        tb2.e eVar = tb2.e.f363001m;
        zn1Var.set(15, (eVar == null || (str3 = ((zd2.v0) eVar.a(zd2.v0.class)).T2) == null) ? "" : str3);
        if (!(str5 == null || str5.length() == 0)) {
            zn1Var.set(11, com.tencent.mm.protobuf.g.c(str5));
        }
        i4Var.h((rq0) zn1Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j17))), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = zn1Var;
        ao1 ao1Var = new ao1();
        ao1Var.set(0, new kd());
        kd kdVar = (kd) ao1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ao1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetshopshelf";
        lVar.f66577d = 4049;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGetShoppingShelf", "init " + zn1Var.getLong(3) + ", " + zn1Var.getInteger(6) + ", " + zn1Var.getString(5) + ",requestId:" + zn1Var.getString(8) + ",pullScene:" + zn1Var.getInteger(10) + ",ux_info:" + zn1Var.getByteString(11), null);
    }

    @Override // qp2.j
    public List p() {
        zn1 zn1Var = this.f344080v;
        return ph5.c0.i(new oh5.l("pull_scene", String.valueOf(zn1Var.getInteger(10))), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(zn1Var.getInteger(6))));
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ao1 resp = (ao1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f344079u;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "shopping list result:" + ah0.b0.g(resp), null);
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            c6 c6Var = k0Var != null ? (c6) k0Var.business(c6.class) : null;
            if (c6Var == null) {
                return;
            }
            String string = resp.getString(17);
            if (string == null) {
                string = "";
            }
            c6Var.M = string;
        }
    }
}
