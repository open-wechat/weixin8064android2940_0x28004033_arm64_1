package g32;

import java.util.LinkedList;
import wq4.al2;
import wq4.dw1;
import wq4.j21;
import wq4.k21;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class w0 extends qp2.j {

    /* renamed from: t */
    public final u0 f235768t;

    /* renamed from: u */
    public final String f235769u;

    /* JADX WARN: Illegal instructions before constructor call */
    public w0(String str, String str2, String str3, int i16, Integer num, String str4, u0 u0Var, al2 al2Var, int i17, Integer num2, LinkedList linkedList, int i18, kotlin.jvm.internal.i iVar) {
        String noticeId = (i18 & 1) != 0 ? "" : str;
        String appid = (i18 & 2) != 0 ? "" : str2;
        String anchorFinderUsername = (i18 & 4) == 0 ? str3 : "";
        int i19 = (i18 & 8) != 0 ? 0 : i16;
        Integer num3 = (i18 & 16) != 0 ? null : num;
        String str5 = (i18 & 32) != 0 ? null : str4;
        u0 u0Var2 = (i18 & 64) != 0 ? null : u0Var;
        al2 al2Var2 = (i18 & 128) != 0 ? null : al2Var;
        int i26 = (i18 & 256) != 0 ? 0 : i17;
        Integer num4 = (i18 & 512) != 0 ? 0 : num2;
        LinkedList noticeTypeList = (i18 & 1024) != 0 ? new LinkedList() : linkedList;
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        kotlin.jvm.internal.o.g(noticeTypeList, "noticeTypeList");
        super(al2Var2, null, 2, null);
        this.f235768t = u0Var2;
        this.f235769u = "Finder.CgiFinderGetLiveNotice";
        j21 j21Var = new j21();
        j21Var.set(1, noticeId);
        if ((appid.length() > 0) || num3 != null || str5 != null) {
            dw1 dw1Var = new dw1();
            dw1Var.set(0, Integer.valueOf(num3 != null ? num3.intValue() : 1));
            dw1Var.set(3, str5);
            dw1Var.set(1, appid);
            j21Var.set(2, dw1Var);
        }
        j21Var.set(3, anchorFinderUsername);
        j21Var.set(4, Integer.valueOf(i19));
        j21Var.set(5, Integer.valueOf(i26));
        j21Var.set(6, Integer.valueOf(num4 != null ? num4.intValue() : 0));
        j21Var.set(7, noticeTypeList);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = j21Var;
        k21 k21Var = new k21();
        k21Var.set(0, new kd());
        kd kdVar = (kd) k21Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = k21Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlivenotice";
        lVar.f66577d = 5872;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetLiveNotice", "init noticeId:" + noticeId + " order:" + i26 + " appid:" + appid, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        k21 resp = (k21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235769u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
        ah0.v.V(new v0(this, i16, i17, str, resp));
    }
}
