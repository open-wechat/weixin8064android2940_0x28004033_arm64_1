package wa0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.r0;
import java.io.UnsupportedEncodingException;
import mh4.u1;
import rg0.j1;
import wq4.de5;

@cv4.b
/* loaded from: classes4.dex */
public class u extends bv4.w implements xa0.z, xa0.d0 {
    public void aa(String str, String str2, int i16, long j16) {
        if (x8.K0(str) || !str.startsWith("wrd")) {
            return;
        }
        try {
            String str3 = String.format("%s,%s,%s,%s", r0.b(str2, "utf8"), Integer.valueOf(i16), str, Long.valueOf(j16));
            m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "kvReportTopStoryOpenWebViewError 15728 %s", str3);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(15728, str3);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    public void da(String str, int i16) {
        if (x8.K0(str) || !str.startsWith("wrd")) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(900L, i16, 1L, false);
    }

    public void fa(String str) {
        m2.j("MicroMsg.TopStory.TopStoryReportApiLogic", "reportTopStoryWebViewVisitTime %s", str);
        de5 de5Var = new de5();
        de5Var.f397325t = str;
        j1.d().g(new u1(de5Var));
    }
}
