package u11;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.appbrand.report.AppBrandRecommendStatObj;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import wq4.gs4;
import wq4.j65;
import wq4.k10;
import wq4.k65;
import wq4.r85;
import wq4.u85;
import wq4.w7;

/* loaded from: classes8.dex */
public abstract class f extends i {
    public f(int i16, long j16, long j17, AppBrandRecommendStatObj appBrandRecommendStatObj) {
        k(p(i16, j16, j17, appBrandRecommendStatObj).a());
    }

    public static l p(int i16, long j16, long j17, AppBrandRecommendStatObj appBrandRecommendStatObj) {
        m2.j("MicroMsg.Recommend.CgiRTReportRecommdClick", "clickType:%d, page_stay_time:%d, app_stay_time:%d, recommendStatObj:%s", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), appBrandRecommendStatObj.toString());
        l lVar = new l();
        j65 j65Var = new j65();
        u85 u85Var = new u85();
        r85 r85Var = new r85();
        u85Var.f411411d = appBrandRecommendStatObj.f82710r;
        k10 k10Var = new k10();
        k10Var.f402799d = w4.l(a3.f181960a);
        k10Var.f402800e = appBrandRecommendStatObj.f82708p;
        k10Var.f402801f = appBrandRecommendStatObj.f82709q;
        j65Var.f402122d = u85Var;
        j65Var.f402123e = r85Var;
        r85Var.f408875d = i16;
        int i17 = appBrandRecommendStatObj.f82707o;
        String str = appBrandRecommendStatObj.f82706n;
        String str2 = appBrandRecommendStatObj.f82702g;
        String str3 = appBrandRecommendStatObj.f82701f;
        String str4 = appBrandRecommendStatObj.f82699d;
        if (i16 == 1) {
            gs4 gs4Var = new gs4();
            gs4Var.f400249d = str4;
            gs4Var.f400250e = appBrandRecommendStatObj.f82700e;
            gs4Var.f400251f = "" + System.currentTimeMillis();
            gs4Var.f400252g = str3;
            gs4Var.f400253h = str2;
            gs4Var.f400254i = str;
            gs4Var.f400255m = i17;
            gs4Var.f400256n = (int) j16;
            gs4Var.f400257o = (int) j17;
            r85Var.f408876e = gs4Var;
        } else {
            w7 w7Var = new w7();
            w7Var.f413199d = str4;
            w7Var.f413200e = "" + System.currentTimeMillis();
            w7Var.f413201f = str3;
            w7Var.f413202g = str2;
            w7Var.f413203h = str;
            w7Var.f413204i = i17;
            w7Var.f413205m = (int) j17;
            r85Var.f408877f = w7Var;
        }
        lVar.f66574a = j65Var;
        lVar.f66575b = new k65();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/rtreportrecommdclick";
        lVar.f66577d = 2799;
        return lVar;
    }
}
