package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.assist.b3;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.LinkedList;
import wq4.bx2;
import wq4.fo1;
import wq4.go1;
import wq4.kd;
import wq4.ny2;
import wq4.oh5;
import wq4.pi1;
import wq4.ts4;
import wq4.zy2;

/* loaded from: classes3.dex */
public final class v extends qp2.j {

    /* renamed from: t */
    public final String f267361t;

    /* renamed from: u */
    public final fo1 f267362u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String appid, int i16, boolean z16, String str, boolean z17, bx2 bx2Var, int i17, kotlin.jvm.internal.i iVar) {
        super(null, null, 2, null);
        z16 = (i17 & 4) != 0 ? false : z16;
        str = (i17 & 8) != 0 ? null : str;
        z17 = (i17 & 16) != 0 ? false : z17;
        bx2Var = (i17 & 32) != 0 ? null : bx2Var;
        kotlin.jvm.internal.o.g(appid, "appid");
        this.f267361t = "Finder.CgiFinderLiveGetUserGameConfig";
        fo1 fo1Var = new fo1();
        this.f267362u = fo1Var;
        fo1Var.set(1, i4.f235504a.a(5274));
        fo1Var.set(2, np2.c.f(this.f338750n));
        fo1Var.set(3, appid);
        fo1Var.set(4, Integer.valueOf(i16));
        fo1Var.set(5, b3.f96532a.f());
        fo1Var.set(10, Boolean.valueOf(z16));
        pi1 pi1Var = new pi1();
        ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).getClass();
        String strB = i34.b.f266609a.b();
        m2.j("MicroMsg.MagicLiveCardOuterService", "getFinderLiveGameAppVersion version:".concat(strB), null);
        pi1Var.set(0, strB);
        fo1Var.set(11, pi1Var);
        ts4 ts4Var = new ts4();
        ts4Var.set(1, str);
        ts4Var.set(0, Boolean.valueOf(z17));
        fo1Var.set(12, ts4Var);
        fo1Var.set(13, bx2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fo1Var;
        go1 go1Var = new go1();
        go1Var.set(0, new kd());
        kd kdVar = (kd) go1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = go1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetusergameconfig";
        lVar.f66577d = 5274;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveGetUserGameConfig", "init " + appid + ", " + i16, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        zy2 zy2Var;
        zy2 zy2Var2;
        go1 resp = (go1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        sb6.append(" resp=");
        sb6.append(ah0.b0.g(resp));
        sb6.append(" canshow3d=");
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getGame_user_info_list(...)");
        ny2 ny2Var = (ny2) ph5.n0.X(list);
        sb6.append((ny2Var == null || (zy2Var2 = (zy2) ny2Var.getCustom(5)) == null) ? null : Boolean.valueOf(zy2Var2.getBoolean(17)));
        sb6.append(" 3dInfo=");
        LinkedList list2 = resp.getList(1);
        kotlin.jvm.internal.o.f(list2, "getGame_user_info_list(...)");
        ny2 ny2Var2 = (ny2) ph5.n0.X(list2);
        sb6.append((ny2Var2 == null || (zy2Var = (zy2) ny2Var2.getCustom(5)) == null) ? null : (FinderJumpInfo) zy2Var.getCustom(18));
        m2.j(this.f267361t, sb6.toString(), null);
    }
}
