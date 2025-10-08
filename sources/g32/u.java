package g32;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import java.util.LinkedList;
import wq4.a22;
import wq4.kd;
import wq4.oh5;
import wq4.ra2;
import wq4.xu0;
import wq4.yu0;

/* loaded from: classes3.dex */
public final class u extends qp2.j {

    /* renamed from: t */
    public final String f235736t;

    /* renamed from: u */
    public final xu0 f235737u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(FinderMedia cover_img, String desc, String ticket, String appid, int i16, int i17, a22 a22Var, LinkedList linkedList, Integer num, LinkedList linkedList2, LinkedList linkedList3, Integer num2, LinkedList linkedList4, Integer num3, boolean z16, byte[] bArr, int i18, int i19) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(cover_img, "cover_img");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(ticket, "ticket");
        kotlin.jvm.internal.o.g(appid, "appid");
        this.f235736t = "Finder.CgiFinderCreateGameLivePrepare";
        xu0 xu0Var = new xu0();
        this.f235737u = xu0Var;
        xu0Var.set(1, i4.f235504a.a(6434));
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xu0Var.set(2, np2.c.e(context));
        xu0Var.set(3, cover_img);
        xu0Var.set(4, desc);
        xu0Var.set(6, ticket);
        xu0Var.set(7, appid);
        xu0Var.set(8, Integer.valueOf(i16));
        xu0Var.set(12, Integer.valueOf(i17));
        xu0Var.set(17, linkedList);
        xu0Var.set(18, Integer.valueOf(num3 != null ? num3.intValue() : 0));
        xu0Var.set(11, Integer.valueOf(num != null ? num.intValue() : 0));
        if (!md2.k4.f304092a.O1(true)) {
            xu0Var.set(14, linkedList2);
            xu0Var.set(13, linkedList3);
            xu0Var.set(10, linkedList4);
            xu0Var.set(9, Integer.valueOf(num2 != null ? num2.intValue() : 0));
        }
        ra2 ra2Var = new ra2();
        ra2Var.set(0, a22Var);
        xu0Var.set(16, ra2Var);
        xu0Var.set(20, Integer.valueOf(z16 ? 1 : 0));
        xu0Var.set(19, bArr != null ? new com.tencent.mm.protobuf.g(bArr, 0, bArr.length) : null);
        xu0Var.set(21, Integer.valueOf(i18));
        xu0Var.set(24, Integer.valueOf(i19));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xu0Var;
        yu0 yu0Var = new yu0();
        yu0Var.set(0, new kd());
        kd kdVar = (kd) yu0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = yu0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercreategameliveprepare";
        lVar.f66577d = 6434;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderCreateGameLivePrepare", "init join_team_up_setting:" + i17 + " , anchorSwitchFlag = " + xu0Var.getInteger(18) + ", anchorStatusFlag = " + xu0Var.getInteger(11) + ", acknowledgeSpamMsg:" + z16 + "liveEntranceType:" + i18, null);
        ld2.g2.f297647a.f("Finder.CgiFinderCreateGameLivePrepare", num != null ? num.intValue() : 0);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        yu0 resp = (yu0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235736t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
