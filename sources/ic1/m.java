package ic1;

import com.tencent.mm.autogen.mmdata.rpt.TipsMsgReportStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsIPCData;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public abstract class m {
    public static final void a(TipsMsgInfo tipsMsgInfo) {
        kotlin.jvm.internal.o.g(tipsMsgInfo, "<this>");
        if (!a3.q()) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new TipsIPCData(tipsMsgInfo, false), h.class, null);
            return;
        }
        n nVar = (n) h9.Ma(n.class);
        if (nVar != null) {
            nVar.G0(tipsMsgInfo);
        }
    }

    public static final TipsMsgInfo b(TipsMsgInfo tipsMsgInfo, int i16) {
        kotlin.jvm.internal.o.g(tipsMsgInfo, "<this>");
        TipsMsgReportStruct tipsMsgReportStruct = new TipsMsgReportStruct();
        tipsMsgReportStruct.f58387e = tipsMsgReportStruct.b("Appid", tipsMsgInfo.field_appId, true);
        tipsMsgReportStruct.f58386d = tipsMsgInfo.field_receiveTime;
        tipsMsgReportStruct.f58388f = tipsMsgReportStruct.b("MsgId", tipsMsgInfo.field_msgId, true);
        tipsMsgReportStruct.f58389g = tipsMsgInfo.field_busiType;
        tipsMsgReportStruct.f58390h = tipsMsgInfo.field_msgType;
        tipsMsgReportStruct.f58391i = i16;
        tipsMsgReportStruct.k();
        return tipsMsgInfo;
    }

    public static final void c(TipsMsgInfo tipsMsgInfo) {
        kotlin.jvm.internal.o.g(tipsMsgInfo, "<this>");
        if (tipsMsgInfo.field_msgType != 1) {
            b(tipsMsgInfo, 3);
            a(tipsMsgInfo);
            m2.j("TipsMsgInfo", "ignore info = " + tipsMsgInfo, null);
            return;
        }
        if (a3.q()) {
            n nVar = (n) h9.Ma(n.class);
            if (nVar != null) {
                nVar.x0(tipsMsgInfo);
            }
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new TipsIPCData(tipsMsgInfo, true), h.class, null);
        }
        b(tipsMsgInfo, 2);
    }
}
