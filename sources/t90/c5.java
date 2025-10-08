package t90;

import com.tencent.mm.autogen.events.ReportAdClickEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class c5 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public final mt3.h0 f362452d;

    public c5() {
        super(0);
        this.f362452d = new b5(this);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str;
        String str2;
        boolean z16;
        boolean z17;
        SnsAdClick snsAdClick;
        AdSnsInfo adSnsInfoX0;
        String str3;
        SnsAdClick snsAdClick2;
        mt3.a aVar;
        boolean z18;
        int i16;
        String str4;
        int i17;
        wq4.p2 p2Var;
        wq4.p2 p2Var2;
        String str5 = "callback";
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdClickListener");
        ReportAdClickEvent reportAdClickEvent = (ReportAdClickEvent) iEvent;
        String str6 = "";
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdClickListener");
        if (rg0.j1.a()) {
            try {
                snsAdClick = reportAdClickEvent.f52027g.f214493a;
                adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(snsAdClick.f67322f);
            } catch (Exception e16) {
                e = e16;
                str = "com.tencent.mm.feature.sns.listener.ReportAdClickListener";
                str2 = "MicroMsg.ReportAdClickListener";
            }
            if (adSnsInfoX0 != null) {
                SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0.convertToSnsInfo();
                ADInfo atAdInfo = snsAdClick.f67320d == 2 ? snsInfoConvertToSnsInfo.getAtAdInfo() : snsInfoConvertToSnsInfo.getAdInfo();
                ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ga(12076, "ClickAdFeed", pw3.x0.t0(snsInfoConvertToSnsInfo.field_snsId));
                if (atAdInfo == null) {
                    str = "com.tencent.mm.feature.sns.listener.ReportAdClickListener";
                    z16 = false;
                    SnsMethodCalculate.markEndTimeMs(str5, str);
                    z17 = z16;
                    SnsMethodCalculate.markEndTimeMs(str5, str);
                    return z17;
                }
                String str7 = atAdInfo.waidPkg;
                String strD = d14.c.d(str7);
                mt3.a aVar2 = new mt3.a();
                if (pw3.l0.Z()) {
                    aVar2.f306565a = pw3.l0.s(snsInfoConvertToSnsInfo);
                }
                aVar2.f306566b = pw3.l0.x(snsInfoConvertToSnsInfo);
                aVar2.f306567c = (int) snsAdClick.f67332s;
                aVar2.f306568d = snsAdClick.f67333t;
                aVar2.f306574j = snsAdClick;
                aVar2.f306575k = atAdInfo.uxInfo;
                aVar2.f306577m = atAdInfo.aid;
                aVar2.f306578n = atAdInfo.traceid;
                aVar2.f306579o = atAdInfo.pId;
                aVar2.f306576l = snsInfoConvertToSnsInfo.getAdXml().adExtInfo;
                aVar2.f306580p = snsAdClick.f67334u;
                aVar2.f306581q = snsInfoConvertToSnsInfo.getAdXml().isForbidAutoPlay() ? 1 : 0;
                if (atAdInfo.isWeapp() && nr3.s3.b(snsInfoConvertToSnsInfo.getAdXml())) {
                    aVar2.f306569e = nr3.s3.a(atAdInfo.actionExtWeApp.f156217a) ? 1 : 0;
                }
                aVar2.f306570f = xq3.b.d();
                xq3.b.c();
                aVar2.f306571g = "";
                aVar2.f306572h = xq3.b.e();
                aVar2.f306573i = xq3.b.a();
                if (snsAdClick.f67320d == 0) {
                    String strH = pw3.l0.H();
                    boolean z19 = x8.f182599a;
                    if (strH != null) {
                        str6 = strH;
                    }
                    aVar2.f306582r = str6;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportAdClickListener", "timelineSessionId=" + aVar2.f306582r, null);
                }
                String strT0 = pw3.x0.t0(snsInfoConvertToSnsInfo.field_snsId);
                int i18 = snsAdClick.f67320d;
                mt3.h0 h0Var = this.f362452d;
                try {
                    if (i18 == 2) {
                        try {
                            StringBuilder sb6 = new StringBuilder("report ad click, at detail, exposureTime=");
                            try {
                                sb6.append(snsAdClick.f67331r);
                                sb6.append(", clkPos=");
                                sb6.append(snsAdClick.f67323g);
                                sb6.append(", source=");
                                sb6.append(snsAdClick.f67320d);
                                sb6.append(", snsId=");
                                sb6.append(strT0);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportAdClickListener", sb6.toString(), null);
                                str3 = "com.tencent.mm.feature.sns.listener.ReportAdClickListener";
                                mt3.k0 k0Var = new mt3.k0(snsAdClick.f67322f, atAdInfo.viewId, snsAdClick.f67323g, snsAdClick.f67324h, snsAdClick.f67321e, "", snsInfoConvertToSnsInfo.getAdType(), snsInfoConvertToSnsInfo.getTimeLine().statExtStr, snsAdClick.f67330q, snsInfoConvertToSnsInfo.getAdSnsInfo().getAtFriendRemindInfoSourceInfo(), snsInfoConvertToSnsInfo.getAdSnsInfo().getAtFriendRemindInfoSelfInfo(), snsAdClick.f67331r, str7, strD, aVar2, null);
                                k0Var.f306717g = h0Var;
                                rg0.j1.i();
                                rg0.j1.n().f345592b.g(k0Var);
                                mt3.u1.c(44, 1, 0, strT0);
                                snsAdClick2 = snsAdClick;
                                aVar = aVar2;
                                str2 = "MicroMsg.ReportAdClickListener";
                                z18 = true;
                            } catch (Exception e17) {
                                e = e17;
                                str3 = "com.tencent.mm.feature.sns.listener.ReportAdClickListener";
                                str2 = "MicroMsg.ReportAdClickListener";
                                str5 = "callback";
                                str = str3;
                                z16 = false;
                                com.tencent.mm.sdk.platformtools.m2.n(str2, e, "report ad click error", new Object[0]);
                                pw3.p.c("clickReportError", e);
                                SnsMethodCalculate.markEndTimeMs(str5, str);
                                z17 = z16;
                                SnsMethodCalculate.markEndTimeMs(str5, str);
                                return z17;
                            }
                        } catch (Exception e18) {
                            e = e18;
                            str3 = "com.tencent.mm.feature.sns.listener.ReportAdClickListener";
                        }
                    } else {
                        str3 = "com.tencent.mm.feature.sns.listener.ReportAdClickListener";
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportAdClickListener", "report ad click, exposureTime=" + snsAdClick.f67331r + ", clkPos=" + snsAdClick.f67323g + ", source=" + snsAdClick.f67320d + ", snsId=" + strT0, null);
                        long j16 = snsAdClick.f67322f;
                        String str8 = atAdInfo.viewId;
                        int i19 = snsAdClick.f67323g;
                        int i26 = snsAdClick.f67324h;
                        int i27 = snsAdClick.f67321e;
                        int adType = snsInfoConvertToSnsInfo.getAdType();
                        String str9 = snsInfoConvertToSnsInfo.getTimeLine().statExtStr;
                        int i28 = snsAdClick.f67330q;
                        com.tencent.mm.protobuf.g timelineRemindInfoSourceInfo = snsInfoConvertToSnsInfo.getAdSnsInfo().getTimelineRemindInfoSourceInfo();
                        com.tencent.mm.protobuf.g timelineRemindInfoSelfInfo = snsInfoConvertToSnsInfo.getAdSnsInfo().getTimelineRemindInfoSelfInfo();
                        long j17 = snsAdClick.f67331r;
                        if (snsAdClick.f67320d == 0) {
                            nr3.i iVar = nr3.i.f313677a;
                            String str10 = "getAdClickQualityInfo";
                            str2 = "MicroMsg.ReportAdClickListener";
                            try {
                                SnsMethodCalculate.markStartTimeMs("getAdClickQualityInfo", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
                                if (snsInfoConvertToSnsInfo.getSnsId() != null) {
                                    aVar = aVar2;
                                    snsAdClick2 = snsAdClick;
                                    i17 = i27;
                                    str10 = "getAdClickQualityInfo";
                                    str4 = str7;
                                    if (pw3.l0.l0(iw1.c0.clicfg_ad_timeline_click_quality_click_report_disabled, 0) != 1) {
                                        wq4.p2 p2Var3 = (wq4.p2) nr3.i.f313680d.get(snsInfoConvertToSnsInfo.getSnsId());
                                        SnsMethodCalculate.markEndTimeMs(str10, "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
                                        p2Var2 = p2Var3;
                                        p2Var = p2Var2;
                                    }
                                } else {
                                    snsAdClick2 = snsAdClick;
                                    str4 = str7;
                                    aVar = aVar2;
                                    i17 = i27;
                                }
                                SnsMethodCalculate.markEndTimeMs(str10, "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
                                p2Var2 = null;
                                p2Var = p2Var2;
                            } catch (Exception e19) {
                                e = e19;
                                str5 = "callback";
                                str = str3;
                                z16 = false;
                                com.tencent.mm.sdk.platformtools.m2.n(str2, e, "report ad click error", new Object[0]);
                                pw3.p.c("clickReportError", e);
                                SnsMethodCalculate.markEndTimeMs(str5, str);
                                z17 = z16;
                                SnsMethodCalculate.markEndTimeMs(str5, str);
                                return z17;
                            }
                        } else {
                            snsAdClick2 = snsAdClick;
                            str4 = str7;
                            aVar = aVar2;
                            str2 = "MicroMsg.ReportAdClickListener";
                            i17 = i27;
                            p2Var = null;
                        }
                        mt3.k0 k0Var2 = new mt3.k0(j16, str8, i19, i26, i17, "", adType, str9, i28, timelineRemindInfoSourceInfo, timelineRemindInfoSelfInfo, j17, str4, strD, aVar, p2Var);
                        k0Var2.f306717g = h0Var;
                        rg0.j1.i();
                        rg0.j1.n().f345592b.g(k0Var2);
                        z18 = true;
                        mt3.u1.c(44, 1, 1, strT0);
                    }
                    nr3.z.s(aVar, 4000000);
                    i16 = snsAdClick2.f67324h;
                    str = str3;
                } catch (Exception e26) {
                    e = e26;
                }
                try {
                    SnsMethodCalculate.markStartTimeMs("reportAdClickTarget", str);
                    if (i16 == 21) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1673, 36);
                    }
                    SnsMethodCalculate.markEndTimeMs("reportAdClickTarget", str);
                    str5 = "callback";
                    SnsMethodCalculate.markEndTimeMs(str5, str);
                    z17 = z18;
                } catch (Exception e27) {
                    e = e27;
                    str5 = "callback";
                    z16 = false;
                    com.tencent.mm.sdk.platformtools.m2.n(str2, e, "report ad click error", new Object[0]);
                    pw3.p.c("clickReportError", e);
                    SnsMethodCalculate.markEndTimeMs(str5, str);
                    z17 = z16;
                    SnsMethodCalculate.markEndTimeMs(str5, str);
                    return z17;
                }
                SnsMethodCalculate.markEndTimeMs(str5, str);
                return z17;
            }
            pw3.p.c("clickReportNoadSnsInfo", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdClickListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ReportAdClickListener", "ReportAdClickEvent arrived before account was ready, ignore it.", null);
            pw3.p.c("clickReportAccNoReady", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ReportAdClickListener");
        }
        str = "com.tencent.mm.feature.sns.listener.ReportAdClickListener";
        z17 = false;
        SnsMethodCalculate.markEndTimeMs(str5, str);
        return z17;
    }
}
