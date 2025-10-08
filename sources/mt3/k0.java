package mt3;

import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigInteger;
import java.util.ArrayList;
import t90.b5;
import wq4.p2;
import wq4.q2;
import wq4.r2;

/* loaded from: classes4.dex */
public class k0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f306714d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f306715e;

    /* renamed from: f */
    public final a f306716f;

    /* renamed from: g */
    public h0 f306717g;

    /* renamed from: h */
    public long f306718h;

    public k0(long j16, String str, int i16, int i17, int i18, String str2, int i19, String str3, int i26, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, long j17, String str4, String str5, a aVar, p2 p2Var) {
        String str6;
        String str7;
        String str8;
        StringBuilder sb6;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new q2();
        lVar.f66575b = new r2();
        ((a2) cw3.q0.e()).getClass();
        SnsMethodCalculate.markStartTimeMs("getAdRecSrc", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsInfo snsInfoE1 = l4.ic().e1(j16);
        int adRecSrc = snsInfoE1 == null ? 0 : snsInfoE1.getAdRecSrc();
        SnsMethodCalculate.markEndTimeMs("getAdRecSrc", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (adRecSrc != 2) {
            lVar.f66576c = "/cgi-bin/mmoc-bin/ad/click";
            lVar.f66577d = 1232;
        } else {
            lVar.f66576c = "/cgi-bin/mmux-bin/adclick";
            lVar.f66577d = 1817;
        }
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f306714d = oVarA;
        m2.j("MicroMsg.NetSceneAdClick", "source %d, uri %s", Integer.valueOf(adRecSrc), oVarA.f66622c);
        q2 q2Var = (q2) oVarA.f66620a.f66594a;
        q2Var.f407937e = i16;
        q2Var.f407936d = str;
        q2Var.f407939g = i18;
        q2Var.f407938f = str2;
        q2Var.f407942m = System.currentTimeMillis();
        q2Var.f407944o = i19;
        q2Var.f407945p = i17;
        q2Var.f407946q = adRecSrc;
        q2Var.f407947r = str3;
        q2Var.f407948s = i26;
        q2Var.f407951v = j17;
        q2Var.f407952w = aVar.f306570f;
        q2Var.C = aVar.f306571g;
        q2Var.f407954y = str4;
        q2Var.f407953x = str5;
        if (gVar2 != null) {
            q2Var.f407950u = gVar2;
        }
        if (gVar != null) {
            q2Var.f407949t = gVar;
        }
        this.f306716f = aVar;
        q2Var.f407955z = aVar.f306567c;
        q2Var.A = aVar.f306566b;
        q2Var.B = aVar.f306565a;
        q2Var.G = aVar.f306573i;
        q2Var.F = aVar.f306572h;
        q2Var.H = aVar.f306568d;
        q2Var.I = js4.d.b() ? 1 : 0;
        q2Var.f407935J = is4.a.o(a3.f181960a);
        q2Var.K = aVar.f306569e;
        String str9 = aVar.f306580p;
        q2Var.M = str9 == null ? "" : str9;
        String str10 = aVar.f306575k;
        q2Var.L = str10 == null ? "" : str10;
        q2Var.N = aVar.f306581q;
        q2Var.P = aVar.f306582r;
        if (p2Var != null) {
            q2Var.Q = p2Var;
            str6 = "";
            str7 = "click_feed_x=" + p2Var.f406985d + ", click_feed_y=" + p2Var.f406986e + ", click_screen_x=" + p2Var.f406987f + ", click_screen_y=" + p2Var.f406988g + ", feed_width=" + p2Var.f406989h + ", feed_height=" + p2Var.f406990i + ", screen_width=" + p2Var.f406991m + ", screen_height=" + p2Var.f406992n;
            m2.j("MicroMsg.NetSceneAdClick", "adClickQualityInfoString = " + str7, null);
        } else {
            str6 = "";
            str7 = str6;
        }
        try {
            try {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2044, 11);
                sb6 = new StringBuilder("##snsId:");
                String str11 = str7;
                sb6.append(new BigInteger(Long.toBinaryString(j16), 2).toString());
                sb6.append(", minishop_uuid:");
                sb6.append(q2Var.M);
                sb6.append(", clickPos:");
                sb6.append(i16);
                sb6.append(", clickAction:");
                sb6.append(i17);
                sb6.append(", sceneType:");
                sb6.append(i18);
                sb6.append(", descXml:");
                sb6.append(str2);
                sb6.append(", adtype:");
                sb6.append(i19);
                sb6.append(", snsStatStr:");
                sb6.append(str3);
                sb6.append(", flipStatus:");
                sb6.append(i26);
                sb6.append(", remind_source_info.length:");
                sb6.append(gVar == null ? 0 : gVar.f181696a.length);
                sb6.append(", remind_self_info.length:");
                sb6.append(gVar2 == null ? 0 : gVar2.f181696a.length);
                sb6.append(", exposure_start_time:");
                sb6.append(j17);
                sb6.append(", followStatus:");
                sb6.append(q2Var.A);
                sb6.append(", installStatus:");
                sb6.append(q2Var.B);
                sb6.append(", videoCurTime:");
                sb6.append(q2Var.f407955z);
                sb6.append(", oaid:");
                sb6.append(q2Var.f407952w);
                sb6.append(", imei:");
                sb6.append(q2Var.C);
                sb6.append(", waidPkg:");
                String str12 = str6;
                sb6.append(str4);
                sb6.append(", waid:");
                sb6.append(str5);
                sb6.append(", ua:");
                sb6.append(q2Var.F);
                sb6.append(", relieved_buy_show:");
                sb6.append(q2Var.K);
                sb6.append(", common_device_id:");
                sb6.append(q2Var.G);
                sb6.append(", sub_clickpos:");
                sb6.append(q2Var.H);
                sb6.append(", elder_mode:");
                sb6.append(str12 + q2Var.I);
                sb6.append(", font_level:");
                sb6.append(str12 + q2Var.f407935J);
                sb6.append(", uxInfo:");
                sb6.append(q2Var.L);
                sb6.append(", forbidAutoPlay:");
                sb6.append(q2Var.N);
                sb6.append(", sessionId:");
                sb6.append(q2Var.P);
                sb6.append(", click_quality_info:");
                sb6.append(str11);
                str8 = "MicroMsg.NetSceneAdClick";
            } catch (Throwable th6) {
                th = th6;
                str8 = "MicroMsg.NetSceneAdClick";
            }
            try {
                m2.j(str8, sb6.toString(), null);
                StringBuilder sb7 = new StringBuilder("viewId.length=");
                sb7.append(str == null ? 0 : str.length());
                sb7.append(", viewId=");
                sb7.append(str);
                m2.j(str8, sb7.toString(), null);
            } catch (Throwable th7) {
                th = th7;
                m2.e(str8, th.toString(), null);
            }
        } catch (Throwable th8) {
            th = th8;
            str8 = "MicroMsg.NetSceneAdClick";
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f306715e = u0Var;
        if (this.f306717g != null) {
            this.f306718h = System.currentTimeMillis();
            ((b5) this.f306717g).getClass();
            SnsMethodCalculate.markStartTimeMs("startAdClickCGI", "com.tencent.mm.feature.sns.listener.ReportAdClickListener$1");
            nr3.z.s(this.f306716f, 4000001);
            SnsMethodCalculate.markEndTimeMs("startAdClickCGI", "com.tencent.mm.feature.sns.listener.ReportAdClickListener$1");
        }
        return dispatch(sVar, this.f306714d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1232;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        boolean z16;
        m2.j("MicroMsg.NetSceneAdClick", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.f306718h);
        if (i17 == 0 && i18 == 0) {
            z16 = true;
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2044, 12);
            z16 = false;
        }
        h0 h0Var = this.f306717g;
        if (h0Var != null) {
            ((b5) h0Var).getClass();
            SnsMethodCalculate.markStartTimeMs("adClickCGIFinish", "com.tencent.mm.feature.sns.listener.ReportAdClickListener$1");
            ArrayList arrayList = nr3.z.f313933a;
            SnsMethodCalculate.markStartTimeMs("reportTimelineAdClickCgiFinish", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            a aVar = this.f306716f;
            if (aVar == null) {
                m2.e("AdConversionOnlineReportHelper", "reportTimelineAdClickCgiFinish, params is null", null);
                SnsMethodCalculate.markEndTimeMs("reportTimelineAdClickCgiFinish", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            } else {
                SnsAdClick snsAdClick = aVar.f306574j;
                if (snsAdClick == null) {
                    m2.e("AdConversionOnlineReportHelper", "reportTimelineAdClickCgiFinish, snsAdClick is null", null);
                    SnsMethodCalculate.markEndTimeMs("reportTimelineAdClickCgiFinish", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                } else {
                    int i19 = z16 ? 4000003 : 4000002;
                    try {
                    } catch (Throwable th6) {
                        m2.e("AdConversionOnlineReportHelper", "reportTimelineAdClickCgiFinish, eventId is " + i19 + ", exp is " + th6.toString(), null);
                    }
                    if (nr3.z.f313933a.contains(Integer.valueOf(snsAdClick.f67323g))) {
                        m2.j("AdConversionOnlineReportHelper", "reportTimelineAdClickCgiFinish, except current click pos, the pos is " + snsAdClick.f67323g, null);
                        SnsMethodCalculate.markEndTimeMs("reportTimelineAdClickCgiFinish", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                    } else {
                        pw3.e eVar = new pw3.e();
                        eVar.m(i19);
                        eVar.o(aVar.f306575k);
                        eVar.c(aVar.f306576l);
                        eVar.g(iCurrentTimeMillis);
                        eVar.p(aVar.f306577m);
                        eVar.n(aVar.f306578n);
                        eVar.q(aVar.f306579o);
                        bv3.t0.a(eVar.a());
                        SnsMethodCalculate.markEndTimeMs("reportTimelineAdClickCgiFinish", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("adClickCGIFinish", "com.tencent.mm.feature.sns.listener.ReportAdClickListener$1");
        }
        try {
            r2 r2Var = (r2) this.f306714d.f66621b.f66604a;
            m2.j("MicroMsg.NetSceneAdClick", "resp=" + r2Var.f408652d + ", msg=" + r2Var.f408653e, null);
        } catch (Exception unused) {
        }
        this.f306715e.onSceneEnd(i17, i18, str, this);
    }
}
