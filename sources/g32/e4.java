package g32;

import java.util.LinkedList;
import nt0.kc;
import pp2.ua;
import wq4.f41;
import wq4.g41;
import wq4.kd;
import wq4.uf1;
import wq4.ui2;

/* loaded from: classes7.dex */
public final class e4 extends com.tencent.mm.modelbase.i {
    public e4(LinkedList userList) {
        kotlin.jvm.internal.o.g(userList, "userList");
        f41 f41Var = new f41();
        f41Var.set(1, i4.f235504a.a(6688));
        f41Var.set(2, userList);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = f41Var;
        g41 g41Var = new g41();
        g41Var.set(0, new kd());
        lVar.f66575b = g41Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetprivatemsgcontactextinfolist";
        lVar.f66577d = 6688;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.CgiPrivateMsgContactExtInfo", "CgiPrivateMsgContactExtInfo init userNameList.size = " + userList.size(), null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        Object objB;
        LinkedList list;
        g41 g41Var = (g41) fVar;
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(", resp: ");
        if (g41Var == null || (objB = ah0.b0.b(g41Var)) == null) {
            objB = " null";
        }
        sb6.append(objB);
        com.tencent.mm.sdk.platformtools.m2.j("Cgi.CgiPrivateMsgContactExtInfo", sb6.toString(), null);
        if (i16 == 0 && i17 == 0) {
            if (g41Var != null) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_ENTER_PERSONAL_MSG_REFRESH_INTERVAL_INT_SYNC, Integer.valueOf(g41Var.getInteger(2)));
            }
            if (g41Var == null || (list = g41Var.getList(1)) == null) {
                return;
            }
            int i18 = 0;
            for (Object obj : list) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ui2 ui2Var = (ui2) obj;
                ua uaVarKa = ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).Ka(ui2Var.getString(0));
                if (!(uaVarKa instanceof b32.s1)) {
                    uaVarKa = null;
                }
                b32.s1 s1Var = uaVarKa != null ? (b32.s1) uaVarKa : null;
                if (s1Var != null) {
                    uf1 uf1Var = new uf1();
                    uf1Var.set(0, ui2Var.getList(1));
                    uf1 uf1Var2 = s1Var.field_badgeInfoList;
                    byte[] byteArray = uf1Var2 != null ? uf1Var2.toByteArray() : null;
                    if (byteArray == null) {
                        byteArray = new byte[0];
                    }
                    if (!com.tencent.mm.sdk.platformtools.z2.b(byteArray).equals(com.tencent.mm.sdk.platformtools.z2.b(uf1Var.toByteArray())) || s1Var.field_rewardTotalAmountInWecoin != ui2Var.getLong(2) || s1Var.field_interactionCount != ui2Var.getLong(3) || s1Var.field_follow_Flag != ui2Var.getInteger(4) || s1Var.field_is_my_member != ui2Var.getBoolean(5)) {
                        s1Var.field_badgeInfoList = uf1Var;
                        s1Var.field_personalMsgUpdateTime = kc.c();
                        s1Var.field_rewardTotalAmountInWecoin = ui2Var.getLong(2);
                        s1Var.field_interactionCount = ui2Var.getLong(3);
                        s1Var.field_follow_Flag = ui2Var.getInteger(4);
                        s1Var.field_is_my_member = ui2Var.getBoolean(5);
                        ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).Sa(s1Var);
                    }
                }
                i18 = i19;
            }
        }
    }
}
