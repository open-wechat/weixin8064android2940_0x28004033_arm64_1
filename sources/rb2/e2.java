package rb2;

import g32.i4;
import java.util.ArrayList;
import wq4.f62;
import wq4.g62;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes.dex */
public final class e2 extends y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(String str, ArrayList selectChatRoomList, ArrayList selectUserList) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(selectChatRoomList, "selectChatRoomList");
        kotlin.jvm.internal.o.g(selectUserList, "selectUserList");
        f62 f62Var = new f62();
        f62Var.set(1, i4.f235504a.b(8586, this.f338750n));
        f62Var.set(2, str);
        f62Var.getList(3).addAll(selectChatRoomList);
        f62Var.getList(4).addAll(selectUserList);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = f62Var;
        g62 g62Var = new g62();
        g62Var.set(0, new kd());
        kd kdVar = (kd) g62Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = g62Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivevisibilityorchargesettings";
        lVar.f66577d = 8586;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        g62 resp = (g62) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveVisibilityOrChargeSettingsRequest", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
