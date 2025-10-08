package t90;

import com.tencent.mm.autogen.events.ReportAdH5LoadEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import dl.xq;

/* loaded from: classes4.dex */
public class e5 extends com.tencent.mm.sdk.event.n {
    public e5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        xq xqVar;
        SnsAdClick snsAdClick;
        AdSnsInfo adSnsInfoX0;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
        ReportAdH5LoadEvent reportAdH5LoadEvent = (ReportAdH5LoadEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
        boolean z16 = false;
        if (rg0.j1.a()) {
            try {
                xqVar = reportAdH5LoadEvent.f52028g;
                snsAdClick = xqVar.f214594a;
                adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(snsAdClick.f67322f);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportAdH5LoadListener", "ad h5 report, snsId=" + pw3.x0.t0(snsAdClick.f67322f) + ", reportType=" + xqVar.f214597d + ", errCode=" + xqVar.f214596c, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ReportAdH5LoadListener", e16, "report load ad h5 error", new Object[0]);
            }
            if (adSnsInfoX0 != null) {
                SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0.convertToSnsInfo();
                ADInfo atAdInfo = snsAdClick.f67320d == 2 ? snsInfoConvertToSnsInfo.getAtAdInfo() : snsInfoConvertToSnsInfo.getAdInfo();
                if (atAdInfo != null) {
                    if (snsAdClick.f67320d == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportAdH5LoadListener", "at_friend_detail report ad h5 load", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportAdH5LoadListener", "report ad h5 load", null);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16972, Long.valueOf(snsAdClick.f67322f), Integer.valueOf(snsAdClick.f67321e), atAdInfo.uxInfo, Integer.valueOf(snsInfoConvertToSnsInfo.getAdRecSrc()), snsInfoConvertToSnsInfo.getTimeLine().statExtStr, xqVar.f214595b, Integer.valueOf(xqVar.f214597d), Integer.valueOf(xqVar.f214596c), Long.valueOf(xqVar.f214598e));
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
            } else {
                SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(snsAdClick.f67322f);
                StringBuilder sb6 = new StringBuilder("report ad h5, AdSnsInfo==null, uxInfo=");
                sb6.append(xqVar.f214599f);
                sb6.append(", snsInfo==null?");
                sb6.append(snsInfoE1 == null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportAdH5LoadListener", sb6.toString(), null);
                String str = "";
                if (snsInfoE1 != null) {
                    String str2 = xqVar.f214599f;
                    int adRecSrc = snsInfoE1.getAdRecSrc();
                    TimeLineObject timeLine = snsInfoE1.getTimeLine();
                    String str3 = timeLine == null ? "" : timeLine.statExtStr;
                    if (str3 != null) {
                        str = str3;
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16972, Long.valueOf(snsAdClick.f67322f), Integer.valueOf(snsAdClick.f67321e), str2, Integer.valueOf(adRecSrc), str, xqVar.f214595b, Integer.valueOf(xqVar.f214597d), Integer.valueOf(xqVar.f214596c), Long.valueOf(xqVar.f214598e));
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16972, Long.valueOf(snsAdClick.f67322f), Integer.valueOf(snsAdClick.f67321e), xqVar.f214599f, 0, "", xqVar.f214595b, Integer.valueOf(xqVar.f214597d), Integer.valueOf(xqVar.f214596c), Long.valueOf(xqVar.f214598e));
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
                }
            }
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ReportAdH5LoadListener", "ReportAdH5LoadEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdH5LoadListener");
        return z16;
    }
}
