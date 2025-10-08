package com.tencent.mm.plugin.wxpay;

import com.tencent.mm.autogen.events.BypPayMsgReportEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.m1;
import java.util.Map;
import rn0.q;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BypPayMsgReportEvent f178351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PluginWxPay$2 f178352e;

    public f(PluginWxPay$2 pluginWxPay$2, BypPayMsgReportEvent bypPayMsgReportEvent) {
        this.f178352e = pluginWxPay$2;
        this.f178351d = bypPayMsgReportEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        this.f178352e.f178346d.getClass();
        BypPayMsgReportEvent bypPayMsgReportEvent = this.f178351d;
        boolean zK0 = x8.K0(bypPayMsgReportEvent.f51368g.f213561b);
        int i17 = 0;
        m1 m1Var = bypPayMsgReportEvent.f51368g;
        if (!zK0) {
            for (String str : m1Var.f213561b.split("\\|")) {
                int iD1 = x8.D1(str, 0);
                if (iD1 > 0) {
                    g0.INSTANCE.B(2050L, iD1, 1L);
                }
            }
        }
        if (x8.K0(m1Var.f213566g)) {
            int i18 = m1Var.f213564e;
            i17 = m1Var.f213565f;
            i16 = i18;
        } else {
            q qVarU = q.u(m1Var.f213566g);
            if (qVarU != null) {
                Map map = qVarU.D2;
                int iO = x8.O((String) map.get(".msg.appmsg.ext_pay_info.business_type"), 0);
                String str2 = (String) map.get(".msg.appmsg.ext_pay_info.pay_type");
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.equals("wx_f2f") || str2.equals("wx_md")) {
                    int iO2 = x8.O((String) map.get(".msg.appmsg.ext_pay_info.pay_fee"), 0);
                    String str3 = (String) map.get(".msg.appmsg.ext_pay_info.pay_feetype");
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = (String) map.get(".msg.appmsg.ext_pay_info.pay_outtradeno");
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (iO2 > 0 && !x8.K0(str3) && !x8.K0(str4)) {
                        i17 = 1;
                    }
                }
                i16 = i17;
                i17 = iO;
            } else {
                i16 = 0;
            }
        }
        if (i17 == 0) {
            m2.j("MicroMsg.PluginWxPay", "business type is 0, ignore report", null);
            return;
        }
        String str5 = (((("" + m1Var.f213562c + ",") + m1Var.f213560a + ",") + m1Var.f213563d + ",") + i16 + ",") + i17 + "";
        m2.j("MicroMsg.PluginWxPay", "byp report: %s", str5);
        g0 g0Var = g0.INSTANCE;
        g0Var.kvStat(31619, str5);
        if (m1Var.f213560a == 1) {
            if (m1Var.f213563d == 1) {
                g0Var.B(2050L, 4L, 1L);
                return;
            } else {
                g0Var.B(2050L, 7L, 1L);
                return;
            }
        }
        if (m1Var.f213563d == 1) {
            g0Var.B(2050L, 5L, 1L);
            if (i16 == 1) {
                g0Var.B(2050L, 6L, 1L);
                return;
            }
            return;
        }
        g0Var.B(2050L, 8L, 1L);
        if (i16 == 1) {
            g0Var.B(2050L, 9L, 1L);
        }
    }
}
