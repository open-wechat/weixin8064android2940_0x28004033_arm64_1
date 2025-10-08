package cu0;

import bu0.x2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class z {
    public final void a(String str, String str2, int i16) {
        long jG = r.g(str);
        if (jG == -1) {
            m2.j("MicroMsg.BizChatStatusNotifyService", "qy_status_notify bizLocalId == -1,%s", str);
            return;
        }
        int i17 = x2.Fa().R0(jG).field_newUnReadCount;
        x2.Fa().K1(jG);
        h hVarG0 = x2.ya().G0(jG);
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(str2);
        if (p3VarP == null) {
            m2.s("MicroMsg.BizChatStatusNotifyService", "qy_status_notify cvs == null:%s", str2);
            return;
        }
        if (hVarG0.y0(1)) {
            if (p3VarP.i1() > i17) {
                p3VarP.d2(p3VarP.i1() - i17);
                ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, str2);
                return;
            } else {
                p3VarP.d2(0);
                ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, str2);
                ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).i(str2);
                return;
            }
        }
        if (p3VarP.g1() <= i17) {
            ((u1) ((i3) j1.s(i3.class))).ga().d0(str2);
            ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).i(str2);
        } else {
            p3VarP.m1(0);
            p3VarP.b2(p3VarP.g1() - i17);
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, str2);
        }
    }

    public void b(int i16, String str, String str2) {
        if ("EnterpriseChatStatus".equals(str)) {
            String[] strArrSplit = str2.split(";");
            String str3 = strArrSplit[0];
            String str4 = strArrSplit[1];
            int iO = x8.O(strArrSplit[2], 0);
            if (i16 == 7) {
                a(str4, str3, iO);
            } else if (i16 == 8) {
                a(str4, str3, iO);
            } else if (i16 == 9) {
                a(str4, str3, iO);
            }
        }
    }
}
