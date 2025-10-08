package com.tencent.mm.modelstat;

import com.tencent.mm.autogen.mmdata.rpt.MsgHistoryResendActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MsgHistoryWatchReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import nt0.e2;
import nt0.g9;
import nt0.w1;

/* loaded from: classes7.dex */
public abstract class b {
    public static void a(i8 i8Var) {
        if (i8Var == null) {
            return;
        }
        MsgHistoryWatchReportStruct msgHistoryWatchReportStruct = new MsgHistoryWatchReportStruct();
        msgHistoryWatchReportStruct.f56370e = msgHistoryWatchReportStruct.b("ChatNameStr", i8Var.V0(), true);
        msgHistoryWatchReportStruct.f56369d = e2.b(r3);
        msgHistoryWatchReportStruct.k();
    }

    public static void b(i8 i8Var, int i16) {
        String strS;
        if (i8Var == null) {
            return;
        }
        MsgHistoryResendActionReportStruct msgHistoryResendActionReportStruct = new MsgHistoryResendActionReportStruct();
        String strV0 = i8Var.V0();
        boolean z16 = x8.f182599a;
        boolean zE4 = d3.E4(strV0);
        if (zE4 && zE4 && (strS = g9.s(i8Var.j())) != null) {
            strS.length();
        }
        w1.s();
        msgHistoryResendActionReportStruct.f56366d = e2.b(strV0);
        msgHistoryResendActionReportStruct.f56368f = msgHistoryResendActionReportStruct.b("ChatNameStr", strV0, true);
        msgHistoryResendActionReportStruct.f56367e = i16;
        msgHistoryResendActionReportStruct.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.tencent.mm.storage.i8 r8, com.tencent.mm.modelstat.a r9) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelstat.b.c(com.tencent.mm.storage.i8, com.tencent.mm.modelstat.a):void");
    }

    public static void d(i8 i8Var, a aVar, String str, int i16) {
        c(i8Var, aVar);
        if (aVar == a.Click && d3.G3(i8Var.V0())) {
            rn0.q qVarU = rn0.q.u(i8Var.j());
            int i17 = qVarU == null ? 0 : qVarU.f347435i;
            HashMap map = new HashMap();
            map.put("msgid", Long.valueOf(i8Var.P0()));
            map.put("msgtype", Integer.valueOf(i8Var.getType()));
            map.put("submsgtype", Integer.valueOf(i17));
            map.put("chat_name", i8Var.V0());
            map.put("enter_sessionid", str);
            map.put("enter_type", Integer.valueOf(bw.f0.a(i16)));
            map.put("fromtype", Integer.valueOf(i8Var.J0() != 1 ? 11 : 1));
            map.put("view_id", "yuanbao_msg_details");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
    }
}
