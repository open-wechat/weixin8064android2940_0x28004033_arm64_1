package h94;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Set;
import mh4.l2;
import mh4.o1;
import mh4.u1;
import nt0.g9;
import nt0.w1;
import rg0.j1;
import wq4.de5;
import wq4.ja6;
import wq4.ma6;
import wq4.ux6;
import wq4.ym0;

/* loaded from: classes14.dex */
public abstract class d0 {
    public static void a(ja6 ja6Var, ma6 ma6Var, Set set, int i16) {
        StringBuffer stringBuffer = new StringBuffer("isfeedback=1&feedtype=0&businesstype=2&itemtype=");
        stringBuffer.append(ma6Var.A);
        stringBuffer.append("&scene=");
        stringBuffer.append(ja6Var.f402224i);
        stringBuffer.append("&searchid=");
        stringBuffer.append(ja6Var.f402225m);
        stringBuffer.append("&clicktime=");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("&docid=");
        stringBuffer.append(ma6Var.G);
        stringBuffer.append("&docpos=");
        stringBuffer.append(i16);
        stringBuffer.append("&reasonid=");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((ym0) it.next()).f415324d);
            stringBuffer.append("#");
        }
        stringBuffer.append("&reasonwording=");
        StringBuffer stringBuffer2 = new StringBuffer();
        Iterator it5 = set.iterator();
        while (it5.hasNext()) {
            stringBuffer2.append(((ym0) it5.next()).f415325e);
            stringBuffer2.append("#");
        }
        try {
            stringBuffer.append(r0.b(stringBuffer2.toString(), "utf8"));
        } catch (UnsupportedEncodingException unused) {
        }
        stringBuffer.append("&offset=");
        stringBuffer.append(i16);
        stringBuffer.append("&sessionid=");
        stringBuffer.append(l2.f(ja6Var.f402224i));
        stringBuffer.append("&reserveexpand=");
        stringBuffer.append(ma6Var.B);
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportFeedBackClick %s", stringBuffer.toString());
        de5 de5Var = new de5();
        de5Var.f397325t = stringBuffer.toString();
        j1.d().g(new u1(de5Var));
    }

    public static void b(int i16) {
        if (i16 == -21020) {
            oh4.b.a(10);
        } else if (i16 == -21009) {
            oh4.b.a(9);
        } else if (i16 == -10012) {
            oh4.b.a(7);
        } else if (i16 == -10004) {
            oh4.b.a(8);
        } else if (i16 == -1010) {
            oh4.b.a(4);
        } else if (i16 == -1007) {
            oh4.b.a(5);
        } else if (i16 == -1004) {
            oh4.b.a(6);
        } else if (i16 == 416) {
            oh4.b.a(15);
        } else if (i16 == 502) {
            oh4.b.a(14);
        } else if (i16 != 503) {
            switch (i16) {
                case 403:
                    oh4.b.a(12);
                    break;
                case 404:
                    oh4.b.a(11);
                    break;
                case 405:
                    oh4.b.a(16);
                    break;
                default:
                    oh4.b.a(255);
                    break;
            }
        } else {
            oh4.b.a(13);
        }
        oh4.a.a(7);
    }

    public static void c(ma6 ma6Var, int i16, int i17, int i18, dm.g gVar) {
        dm.g gVar2 = gVar == null ? new dm.g() : gVar;
        String str = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", Integer.valueOf(ma6Var.U), Integer.valueOf(i17), Integer.valueOf(i16), Long.valueOf(gVar2.field_startTime), Long.valueOf(gVar2.field_endTime), Integer.valueOf(gVar2.field_averageSpeed), Integer.valueOf(gVar2.field_averageConnectCost), Integer.valueOf(gVar2.field_firstConnectCost), Integer.valueOf(gVar2.field_moovFailReason), Integer.valueOf(gVar2.field_httpStatusCode), gVar2.field_clientIP, gVar2.field_serverIP, gVar2.field_xErrorNo, Integer.valueOf(gVar2.field_cSeqCheck), Integer.valueOf(gVar2.field_isCrossNet ? 1 : 0), Integer.valueOf(gVar2.field_usePrivateProtocol ? 1 : 0), Integer.valueOf(i18));
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportKvTopStoryCdnDownloadError 16270 %s", str);
        ql3.f.INSTANCE.kvStat(16270, str);
        if (i17 != 0) {
            de5 de5Var = new de5();
            String str2 = "videoplayfailreport=1&vt=" + ma6Var.U + "&errorcode=" + i17 + "&filetype=" + i16 + "&startdownloadtime=" + gVar2.field_startTime + "&enddownloadtime=" + gVar2.field_endTime + "&averagespeed=" + gVar2.field_averageSpeed + "&averageconnectcost=" + gVar2.field_averageConnectCost + "&firstconnectcost=" + gVar2.field_firstConnectCost + "&moovfailreason=" + gVar2.field_moovFailReason + "&httpstatuscode=" + gVar2.field_httpStatusCode + "&clientip=" + gVar2.field_clientIP + "&serverip=" + gVar2.field_serverIP + "&xerrno=" + gVar2.field_xErrorNo + "&cseqresult=" + gVar2.field_cSeqCheck + "&crossnet=" + (gVar2.field_isCrossNet ? 1 : 0) + "&privateprotocol=" + (gVar2.field_usePrivateProtocol ? 1 : 0) + "&nettype=" + i18 + "&cdnsourcetype=" + ma6Var.Q + "&cdnscene=" + ma6Var.P + "&expand=" + ma6Var.f404820x;
            de5Var.f397325t = str2;
            String str3 = gVar2.field_httpResponseHeader;
            de5Var.R = str3;
            String str4 = ma6Var.f404803e;
            de5Var.S = str4;
            String str5 = ma6Var.S;
            de5Var.T = str5;
            m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "NetSceneWebSearchReport16270 [logString:%s], [header:%s], [url:%s], [bypass:%s]", str2, str3, str4, str5);
            j1.d().g(new u1(de5Var));
        }
    }

    public static void d(ma6 ma6Var, int i16, String str, int i17) {
        String str2 = String.format("%s,%s,%s,%s,%s", Integer.valueOf(i16), str, ma6Var != null ? ma6Var.G : "", Integer.valueOf(w4.y(a3.f181960a) ? 2 : !w4.s(a3.f181960a) ? 1 : 3), Integer.valueOf(i17));
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportKvTopStoryVideoPlayError %s", str2);
        ql3.f.INSTANCE.kvStat(15248, str2);
    }

    public static void e(ux6 ux6Var, i8 i8Var) {
        String strV0;
        String strS;
        int i16 = 1;
        if (d3.E4(i8Var.V0())) {
            strV0 = i8Var.J0() == 1 ? w1.s() : g9.s(i8Var.j());
            strS = i8Var.V0();
            i16 = 2;
        } else if (i8Var.J0() == 1) {
            strV0 = w1.s();
            strS = i8Var.V0();
        } else {
            strV0 = i8Var.V0();
            strS = w1.s();
        }
        StringBuffer stringBuffer = new StringBuffer("isShareClick=1&relevant_vid=");
        stringBuffer.append(ux6Var.f412057d);
        stringBuffer.append("&relevant_pre_searchid=");
        stringBuffer.append(ux6Var.f412059f);
        stringBuffer.append("&relevant_shared_openid=");
        stringBuffer.append(ux6Var.f412060g);
        stringBuffer.append("&rec_category=");
        long j16 = ux6Var.f412074x;
        if (j16 > 0) {
            stringBuffer.append(j16);
        } else {
            stringBuffer.append(ux6Var.f412061h);
        }
        stringBuffer.append("&source=");
        stringBuffer.append(ux6Var.f412069s);
        stringBuffer.append("&fromUser=");
        stringBuffer.append(strV0);
        stringBuffer.append("&fromScene=");
        stringBuffer.append(i16);
        stringBuffer.append("&targetInfo=");
        stringBuffer.append(strS);
        stringBuffer.append("&expand=");
        stringBuffer.append(ux6Var.f412058e);
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportTopStoryClickShareItem 15371 %s", stringBuffer.toString());
        de5 de5Var = new de5();
        de5Var.f397325t = stringBuffer.toString();
        j1.d().g(new u1(de5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(wq4.x96 r17, java.lang.String r18, long r19) {
        /*
            r0 = r17
            java.util.LinkedList r1 = r0.f414139q
            int r1 = r1.size()
            if (r1 <= 0) goto L28
            java.util.LinkedList r1 = r0.f414139q
            r2 = 0
            java.lang.Object r3 = r1.get(r2)
            wq4.ia6 r3 = (wq4.ia6) r3
            java.lang.String r3 = r3.f401437d
            java.lang.String r4 = "clickTopStory"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L28
            java.lang.Object r1 = r1.get(r2)
            wq4.ia6 r1 = (wq4.ia6) r1
            long r1 = r1.f401438e
            long r1 = r19 - r1
            goto L2a
        L28:
            r1 = 0
        L2a:
            r3 = 1
            int r3 = com.tencent.mm.plugin.websearch.o1.a(r3)
            int r4 = r0.f414134i
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.String r6 = r0.f414138p
            java.lang.String r7 = r0.f414130e
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.Long r10 = java.lang.Long.valueOf(r19)
            int r3 = r0.f414140r
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            int r3 = r0.f414143u
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            java.lang.String r13 = r0.f414145w
            java.lang.Long r14 = java.lang.Long.valueOf(r1)
            java.lang.String r15 = r0.f414146x
            java.lang.String r0 = r0.f414136n
            r9 = r18
            r16 = r0
            java.lang.Object[] r0 = new java.lang.Object[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
            java.lang.String r1 = "%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            java.lang.String r1 = "reportTopStoryHomeUIAction 15466 %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r0}
            java.lang.String r3 = "MicroMsg.TopStory.TopStoryReportApiLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            com.tencent.mm.plugin.report.service.g0 r1 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r2 = 15466(0x3c6a, float:2.1672E-41)
            r1.kvStat(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h94.d0.f(wq4.x96, java.lang.String, long):void");
    }

    public static final void g(ja6 ja6Var, long j16, ma6 ma6Var) {
        if (j16 > 0) {
            Object[] objArr = new Object[8];
            objArr[0] = Integer.valueOf(ja6Var.f402224i);
            objArr[1] = Long.valueOf(j16 / 1000);
            objArr[2] = Long.valueOf(ja6Var.f402223h);
            objArr[3] = 3;
            objArr[4] = "";
            objArr[5] = 2;
            objArr[6] = ma6Var != null ? ma6Var.f404820x : ja6Var.f402220e;
            objArr[7] = ja6Var.f402225m;
            String str = String.format("videoflowbrowsereport=1&scene=%s&staytime=%s&channelid=%s&pageid=%s&nettype=%s&source=%s&expand=%s&searchid=%s", objArr);
            m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportTopStoryVideoPageBrowseTime 15018 %s", str);
            de5 de5Var = new de5();
            de5Var.f397325t = str;
            j1.d().g(new u1(de5Var));
        }
    }

    public static void h(ja6 ja6Var, ma6 ma6Var, String str, String str2, String str3) {
        String str4 = String.format("videosharereport=1&scene=%s&searchid=%s&docid=%s&cdnsourcetype=%s&videoid=%s&optype=%s&fromuser=%s&touser=%s&channelid=%s&optypes=%s&expand=%s", Integer.valueOf(ja6Var.f402224i), ja6Var.f402225m, ma6Var.G, Integer.valueOf(ma6Var.Q), ma6Var.f404806h, 0, str2, str3, Long.valueOf(ja6Var.f402223h), str, ma6Var.f404820x);
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportTopStoryVideoShare 15035 %s", str4);
        de5 de5Var = new de5();
        de5Var.f397325t = str4;
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportTopStoryVideoShare:" + str4, null);
        j1.d().g(new u1(de5Var));
    }

    public static final void i(ja6 ja6Var, ma6 ma6Var, int i16) {
        de5 de5Var = new de5();
        String str = String.format("logname=videopoint&scene=%s&docid=%s&searchid=%s&vid=%s&actiontype=%s&itemtype=%s", Integer.valueOf(ja6Var.f402224i), ma6Var.G, ja6Var.f402225m, ma6Var.f404806h, Integer.valueOf(i16), Integer.valueOf(ma6Var.A));
        de5Var.f397325t = str;
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportVideoPointAction %s", str);
        j1.d().g(new o1(de5Var));
    }
}
