package t90;

import com.tencent.mm.autogen.events.ReportSnsEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.gr;

/* loaded from: classes4.dex */
public class g5 extends com.tencent.mm.sdk.event.n {
    public g5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean z16;
        String str;
        boolean zIsRecExpAd;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportSnsListener");
        ReportSnsEvent reportSnsEvent = (ReportSnsEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportSnsListener");
        if (rg0.j1.a()) {
            gr grVar = reportSnsEvent.f52037g;
            SnsAdClick snsAdClick = grVar.f212955a;
            try {
            } catch (Exception e16) {
                z16 = false;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ReportSnsListener", e16, "report ad click error", new Object[0]);
            }
            if (grVar.f212956b != 1) {
                z16 = false;
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportSnsListener");
            } else if (snsAdClick.f67326m == 1) {
                AdSnsInfo adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(snsAdClick.f67322f);
                if (adSnsInfoX0 == null || !adSnsInfoX0.isRecExpAd()) {
                    com.tencent.mm.plugin.sns.model.l4.lc().o(13155, Long.valueOf(snsAdClick.f67322f), adSnsInfoX0.getAdInfo().uxInfo, Integer.valueOf(snsAdClick.f67321e), Long.valueOf(snsAdClick.f67325i), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(adSnsInfoX0.getRecSrc()), "");
                } else {
                    com.tencent.mm.plugin.sns.model.l4.lc().o(14647, Long.valueOf(snsAdClick.f67322f), adSnsInfoX0.getAdInfo().uxInfo, Integer.valueOf(snsAdClick.f67321e), Long.valueOf(snsAdClick.f67325i), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(adSnsInfoX0.getRecSrc()), "");
                }
                tv0.w.c(750);
                String str2 = adSnsInfoX0.getAdInfo().uxInfo;
                System.currentTimeMillis();
                z16 = false;
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportSnsListener");
            } else {
                AdSnsInfo adSnsInfoX02 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(snsAdClick.f67322f);
                if (adSnsInfoX02 != null) {
                    str = adSnsInfoX02.getAdInfo().uxInfo;
                    zIsRecExpAd = adSnsInfoX02.isRecExpAd();
                } else {
                    str = reportSnsEvent.f52037g.f212957c;
                    if (str == null) {
                        str = "";
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportSnsListener", "ReportSnsEvent, AdSnsInfo==null, uxInfo=".concat(str), null);
                    zIsRecExpAd = false;
                }
                String strA = mt3.p0.a(snsAdClick.f67322f, snsAdClick, str, Integer.valueOf(snsAdClick.f67321e), Long.valueOf(snsAdClick.f67325i), Long.valueOf(System.currentTimeMillis()));
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strA);
                sb6.append(String.format(",%s", snsAdClick.f67327n + ""));
                String string = sb6.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string);
                sb7.append(String.format(",%s", ((System.currentTimeMillis() - snsAdClick.f67325i) - snsAdClick.f67329p) + ""));
                String string2 = sb7.toString();
                if (zIsRecExpAd) {
                    com.tencent.mm.plugin.sns.model.l4.lc().o(14643, string2);
                } else {
                    com.tencent.mm.plugin.sns.model.l4.lc().o(12013, string2);
                }
                tv0.w.c(733);
                System.currentTimeMillis();
                z16 = false;
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportSnsListener");
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ReportSnsListener", "ReportSnsEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportSnsListener");
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportSnsListener");
        return z16;
    }
}
