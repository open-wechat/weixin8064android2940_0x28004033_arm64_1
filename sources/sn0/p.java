package sn0;

import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import wk5.p0;

/* loaded from: classes7.dex */
public interface p extends bv4.m {
    public static final o T0 = o.f357610a;

    static boolean X2(String str) {
        return T0.a(str);
    }

    static void a6(long j16, String str) {
        i8 i8VarO;
        T0.getClass();
        if (j16 > 0) {
            f0 f0Var = g0.U0;
            if (f0Var.d()) {
                String strY0 = p0.y0(oh5.a.b(new Throwable()), 1000);
                try {
                    i8VarO = f0Var.o(str, j16, true);
                } catch (Throwable unused) {
                    m2.e("MicroMsg.DBDataClean.IDataCleanService", "checkMsgTalker error, msgLocalId: " + j16 + ", msgTalker: " + str, null);
                    i8VarO = null;
                }
                if (i8VarO == null || i8VarO.getMsgId() <= 0 || kotlin.jvm.internal.o.b(i8VarO.V0(), str)) {
                    return;
                }
                m2.s("MicroMsg.DBDataClean.IDataCleanService", "found different msgId:" + i8VarO.getMsgId() + ", talker[" + i8VarO.V0() + " -> " + str + "], stack: " + strY0, null);
                MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
                msgRefactorReportStruct.p("msg_check_talker");
                msgRefactorReportStruct.q(com.tencent.mm.sdk.platformtools.z.f182620e);
                msgRefactorReportStruct.s(strY0);
                msgRefactorReportStruct.f56375h = msgRefactorReportStruct.b("msgTalker", i8VarO.V0(), true);
                msgRefactorReportStruct.f56376i = i8VarO.getMsgId();
                msgRefactorReportStruct.f56377j = i8VarO.P0();
                msgRefactorReportStruct.f56374g = i8VarO.getType();
                msgRefactorReportStruct.r(str);
                msgRefactorReportStruct.f56379l = msgRefactorReportStruct.b("str2", v55.n.a(i8VarO).name(), true);
                msgRefactorReportStruct.k();
            }
        }
    }
}
