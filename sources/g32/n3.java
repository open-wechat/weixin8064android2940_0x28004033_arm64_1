package g32;

import java.util.LinkedList;
import wq4.kd;
import wq4.oh5;
import wq4.sf3;
import wq4.tf3;

/* loaded from: classes2.dex */
public final class n3 extends qp2.j {

    /* renamed from: t */
    public final String f235581t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(LinkedList msgList, String str) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(msgList, "msgList");
        this.f235581t = "Finder.CgiFinderTranslation";
        sf3 sf3Var = new sf3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = sf3Var;
        tf3 tf3Var = new tf3();
        tf3Var.setBaseResponse(new kd());
        tf3Var.getBaseResponse().f403045e = new oh5();
        lVar.f66575b = tf3Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/gettranstext";
        lVar.f66577d = 631;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        sf3Var.f409850e = msgList;
        sf3Var.f409849d = msgList.size();
        sf3Var.f409851f = str;
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderTranslation", "init request.MsgCount " + sf3Var.f409849d, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        tf3 resp = (tf3) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235581t, "onCgiEnd errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
