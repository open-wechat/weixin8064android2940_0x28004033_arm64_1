package rb2;

import g32.i4;
import java.util.LinkedList;
import md2.j4;
import wq4.al2;
import wq4.f42;
import wq4.g42;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes3.dex */
public final class c2 extends y {

    /* renamed from: u */
    public final String f343943u;

    /* renamed from: v */
    public final b2 f343944v;

    /* renamed from: w */
    public final f42 f343945w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(long j16, long j17, String nonceId, String anchorUsername, String str, com.tencent.mm.protobuf.g gVar, LinkedList syncReqList, String str2, b2 b2Var, al2 al2Var) {
        String str3;
        super(al2Var);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        kotlin.jvm.internal.o.g(syncReqList, "syncReqList");
        this.f343943u = "Finder.CgiFinderLiveSyncExtraInfo";
        this.f343944v = b2Var;
        f42 f42Var = new f42();
        this.f343945w = f42Var;
        boolean z16 = true;
        f42Var.set(1, i4.f235504a.b(5971, al2Var));
        f42Var.set(6, Long.valueOf(j16));
        f42Var.set(5, Long.valueOf(j17));
        f42Var.set(2, anchorUsername);
        f42Var.set(3, str);
        f42Var.set(4, gVar);
        f42Var.set(7, syncReqList);
        f42Var.set(8, nonceId);
        tb2.e eVar = tb2.e.f363001m;
        f42Var.set(10, (eVar == null || (str3 = ((zd2.v0) eVar.a(zd2.v0.class)).T2) == null) ? "" : str3);
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            f42Var.set(9, com.tencent.mm.protobuf.g.c(str2));
        }
        f42Var.set(11, j4.d(j4.f304079a, null, null, 3, null));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = f42Var;
        g42 g42Var = new g42();
        g42Var.set(0, new kd());
        kd kdVar = (kd) g42Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = g42Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivesyncextrainfo";
        lVar.f66577d = 5971;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveSyncExtraInfo", "init " + f42Var.getLong(6) + ", " + f42Var.getLong(5) + ", " + f42Var.getString(8) + ", ux_info:" + f42Var.getByteString(9), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        g42 resp = (g42) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343943u, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        b2 b2Var = this.f343944v;
        if (b2Var != null) {
            b2Var.a(this, i16, i17, str, resp);
        }
    }
}
