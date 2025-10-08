package km;

import bv4.n0;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public abstract class l0 {
    public static boolean a(i8 i8Var) {
        rn0.q qVarU;
        if (i8Var == null || !d3.A4(i8Var.V0()) || (qVarU = rn0.q.u(i8Var.j())) == null) {
            return false;
        }
        if (!vt0.g.a(qVarU)) {
            if (!(qVarU.f347435i == 44) && !"1001".equals(qVarU.f347461o1)) {
                return false;
            }
        }
        return true;
    }

    public static GroupToolItem b(i8 i8Var) {
        try {
            rn0.q qVarU = rn0.q.u(i8Var.j());
            if (qVarU == null) {
                return null;
            }
            GroupToolItem groupToolItem = new GroupToolItem();
            String str = qVarU.f347430g2;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            groupToolItem.f60756d = str;
            String str3 = qVarU.f347426f2;
            if (str3 != null) {
                str2 = str3;
            }
            groupToolItem.f60757e = str2;
            groupToolItem.f60758f = i8Var.getCreateTime();
            return groupToolItem;
        } catch (Exception e16) {
            m2.e("MicroMsg.roomtools.RoomToolsHelp", "getGroupToolItemFromMsg Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            return null;
        }
    }

    public static rm.h c(String str) {
        if (x8.K0(str)) {
            return null;
        }
        rm.h hVarX0 = ((nm.j) n0.c(nm.j.class)).ga().x0(str);
        if (hVarX0 != null) {
            return hVarX0;
        }
        rm.h hVar = new rm.h();
        hVar.field_chatroomname = str;
        if (((nm.j) n0.c(nm.j.class)).ga().insert(hVar)) {
            return ((nm.j) n0.c(nm.j.class)).ga().x0(str);
        }
        return null;
    }

    public static boolean d(i8 i8Var) {
        rn0.q qVarU;
        return i8Var != null && i8Var.getType() == 436207665 && (qVarU = rn0.q.u(i8Var.X1())) != null && "1001".equals(qVarU.f347461o1);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(java.lang.String r4) {
        /*
            boolean r0 = com.tencent.mm.storage.d3.A4(r4)
            if (r0 == 0) goto L59
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            r1 = 0
            if (r0 != 0) goto L36
            java.lang.Class<nm.j> r0 = nm.j.class
            bv4.m r2 = bv4.n0.c(r0)
            nm.j r2 = (nm.j) r2
            rm.i r2 = r2.ga()
            rm.h r2 = r2.x0(r4)
            if (r2 == 0) goto L37
            int r3 = r2.field_queryState
            if (r3 == 0) goto L37
            r2.field_queryState = r1
            bv4.m r0 = bv4.n0.c(r0)
            nm.j r0 = (nm.j) r0
            rm.i r0 = r0.ga()
            java.lang.String[] r3 = new java.lang.String[r1]
            boolean r0 = r0.update(r2, r3)
            goto L38
        L36:
            r2 = 0
        L37:
            r0 = r1
        L38:
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]
            if (r4 != 0) goto L3f
            java.lang.String r4 = ""
        L3f:
            r3[r1] = r4
            if (r2 != 0) goto L46
            java.lang.String r4 = "null"
            goto L48
        L46:
            java.lang.String r4 = "not_null"
        L48:
            r1 = 1
            r3[r1] = r4
            r4 = 2
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3[r4] = r0
            java.lang.String r4 = "MicroMsg.roomtools.RoomToolsHelp"
            java.lang.String r0 = "resetGroupToolsByTalker roomName:%s groupTools:%s result:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: km.l0.e(java.lang.String):void");
    }
}
