package mh4;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FingerWebSearchActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.GlobalWebSearchClickRateStruct;
import com.tencent.mm.sdk.platformtools.x8;
import q90.r4;
import r90.m4;
import wq4.de5;
import wq4.fa6;

/* loaded from: classes9.dex */
public abstract class e3 {

    /* renamed from: a */
    public static final d3 f305125a = new d3();

    public static void a(int i16, String str) {
        ql3.f.INSTANCE.c(12070, Integer.valueOf(i16), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(0)), str, 4, 0, "", 1, 0);
    }

    public static void b(int i16, int i17, String str, int i18, int i19, String str2, int i26) {
        ql3.f.INSTANCE.c(12098, Integer.valueOf(i16), Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(0)), Integer.valueOf(i17), str, Integer.valueOf(i18), Integer.valueOf(i19), str2, Integer.valueOf(i26));
    }

    public static void c(String str, int i16, int i17, int i18) {
        GlobalWebSearchClickRateStruct globalWebSearchClickRateStruct = new GlobalWebSearchClickRateStruct();
        globalWebSearchClickRateStruct.f55531d = globalWebSearchClickRateStruct.b("Query", str.replace(',', ' '), true);
        globalWebSearchClickRateStruct.f55532e = i16;
        globalWebSearchClickRateStruct.f55533f = i17;
        globalWebSearchClickRateStruct.f55535h = i18;
        globalWebSearchClickRateStruct.f55534g = 0L;
        globalWebSearchClickRateStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchReportLogic", "report12639 %s", globalWebSearchClickRateStruct.n().replace(APLogFileUtil.SEPARATOR_LINE, " "));
    }

    public static void d(int i16, String str, int i17, int i18, String str2, String str3, String str4, String str5, int i19, String str6, long j16, long j17, int i26, String str7, String str8, int i27, int i28) {
        FingerWebSearchActionStruct fingerWebSearchActionStruct = new FingerWebSearchActionStruct();
        fingerWebSearchActionStruct.f55254e = i16;
        fingerWebSearchActionStruct.f55253d = fingerWebSearchActionStruct.b("RequestId", str, true);
        fingerWebSearchActionStruct.f55255f = i17;
        fingerWebSearchActionStruct.f55256g = i18;
        fingerWebSearchActionStruct.f55257h = fingerWebSearchActionStruct.b("HitWordList", str2, true);
        fingerWebSearchActionStruct.f55258i = fingerWebSearchActionStruct.b("HitWordVersion", str3, true);
        fingerWebSearchActionStruct.f55259j = fingerWebSearchActionStruct.b("MsgId", str4, true);
        fingerWebSearchActionStruct.f55260k = fingerWebSearchActionStruct.b("MsgFromUsername", "", true);
        fingerWebSearchActionStruct.f55261l = i19;
        fingerWebSearchActionStruct.f55262m = fingerWebSearchActionStruct.b("ChatRoomID", str6, true);
        fingerWebSearchActionStruct.f55263n = j16;
        fingerWebSearchActionStruct.f55264o = j17;
        fingerWebSearchActionStruct.f55265p = i26;
        fingerWebSearchActionStruct.f55266q = fingerWebSearchActionStruct.b("ShowHitWord", str7, true);
        fingerWebSearchActionStruct.f55267r = fingerWebSearchActionStruct.b("MatchTypeList", str8, true);
        fingerWebSearchActionStruct.f55268s = i27;
        fingerWebSearchActionStruct.f55269t = i28;
        fingerWebSearchActionStruct.k();
        m(fingerWebSearchActionStruct);
    }

    public static final void e(int i16) {
        ql3.f.INSTANCE.idkeyStat(649L, i16, 1L, true);
    }

    public static final void f(int i16, int i17) {
        if (i16 == 21) {
            ql3.f.INSTANCE.idkeyStat(649L, i17, 1L, true);
        }
    }

    public static void g(int i16, int i17, int i18, int i19, String str) {
        ql3.f.INSTANCE.c(14457, Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i16 == 21 ? com.tencent.mm.plugin.websearch.o1.a(1) : com.tencent.mm.plugin.websearch.o1.a(0)), Integer.valueOf(i18), Integer.valueOf(i19), str);
    }

    public static void h() {
        d3 d3Var = f305125a;
        if (d3Var.f305107g) {
            return;
        }
        ql3.f.INSTANCE.c(12044, Integer.valueOf(d3Var.f305101a), Integer.valueOf(d3Var.f305102b), Long.valueOf(d3Var.f305104d / 1000), Long.valueOf(d3Var.f305106f / 1000));
        d3Var.f305107g = true;
    }

    public static void i(fa6 fa6Var, int i16, int i17, int i18, long j16, String str) {
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).getClass();
        if (((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).sa()) {
            return;
        }
        if (fa6Var == null) {
            fa6Var = new fa6();
            fa6Var.f398926d = "";
            fa6Var.f398934o = 0L;
            fa6Var.f398931i = 0;
        }
        if (fa6Var.f398931i == 0) {
            fa6Var.f398931i = i17;
        }
        StringBuffer stringBuffer = new StringBuffer("reddotreport=1&reddotid=");
        String str2 = fa6Var.f398926d;
        stringBuffer.append(str2 != null ? str2 : "");
        stringBuffer.append("&reddotts=");
        stringBuffer.append(fa6Var.f398934o);
        stringBuffer.append("&nettype=");
        stringBuffer.append(com.tencent.mm.plugin.websearch.o1.b());
        stringBuffer.append("&optype=");
        stringBuffer.append(i16);
        stringBuffer.append("&reddottype=");
        stringBuffer.append(fa6Var.f398931i);
        stringBuffer.append("&reddotcnt=");
        stringBuffer.append(i18);
        stringBuffer.append("&reddotconsumets=");
        stringBuffer.append(j16);
        stringBuffer.append("&notshowreason=");
        stringBuffer.append(str);
        stringBuffer.append("&reddotseq=");
        stringBuffer.append(fa6Var.f398939t);
        if (i16 == 100 || i16 == 101 || i16 == 102 || i16 == 108) {
            int i19 = !x8.K0((String) rg0.j1.u().d().l(68377, null)) ? 1 : 0;
            int iR1 = ((r4) ((m4) bv4.n0.c(m4.class))).aa() != null ? ((com.tencent.mm.plugin.sns.storage.r1) ((r4) ((m4) bv4.n0.c(m4.class))).aa()).r1() : 0;
            if (iR1 > 0) {
                stringBuffer.append("&snsreddottype=2&snsreddotcnt=");
                stringBuffer.append(iR1);
            } else if (i19 > 0) {
                stringBuffer.append("&snsreddottype=1&snsreddotcnt=0");
            } else {
                stringBuffer.append("&snsreddottype=0&snsreddotcnt=0");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory", "reportTopStoryRedDot 16399 %s", stringBuffer.toString());
        de5 de5Var = new de5();
        de5Var.f397325t = stringBuffer.toString();
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).getClass();
        rg0.j1.d().g(new u1(de5Var));
    }

    public static void j(String str, long j16, int i16, int i17, int i18, long j17, String str2, int i19) {
        ((rd5.t0) rd5.t0.f344539d).h(new b3(str, j16, i16, i17, i18, j17, str2, i19), "ReportTopStoryRedDotKv");
    }

    public static void k(int i16, int i17, String str, String str2, boolean z16) {
        StringBuffer stringBuffer = new StringBuffer("recnondocreport=1&type=51&content=");
        stringBuffer.append(i16);
        stringBuffer.append("|");
        stringBuffer.append(i17);
        stringBuffer.append("|");
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        stringBuffer.append(str);
        stringBuffer.append("|");
        stringBuffer.append(z16 ? 1 : 0);
        stringBuffer.append("&searchid=");
        if (str2 == null) {
            str2 = "";
        }
        stringBuffer.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory", "reportTopStoryRedDot 14791 %s", stringBuffer.toString());
        de5 de5Var = new de5();
        de5Var.f397325t = stringBuffer.toString();
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).getClass();
        rg0.j1.d().g(new u1(de5Var));
    }

    public static void l() {
        d3 d3Var = f305125a;
        d3Var.f305104d += System.currentTimeMillis() - d3Var.f305103c;
    }

    public static void m(ql3.a aVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchReportLogic", "report%s %s", Integer.valueOf(aVar.g()), aVar.n().replace(APLogFileUtil.SEPARATOR_LINE, " "));
    }
}
