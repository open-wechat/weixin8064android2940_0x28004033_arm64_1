package ja1;

import android.text.TextUtils;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import ia1.h1;
import ia1.j0;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CronetLogic.CronetTaskResult f278786d;

    /* renamed from: e */
    public final /* synthetic */ d f278787e;

    public c(d dVar, CronetLogic.CronetTaskResult cronetTaskResult) {
        this.f278787e = dVar;
        this.f278786d = cronetTaskResult;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        CronetLogic.CronetTaskResult cronetTaskResult = this.f278786d;
        int i16 = (int) cronetTaskResult.totalReceiveByte;
        int i17 = cronetTaskResult.statusCode;
        Integer numValueOf = Integer.valueOf(cronetTaskResult.errorCode);
        CronetLogic.CronetTaskResult cronetTaskResult2 = this.f278786d;
        String str = cronetTaskResult2.errorMsg;
        Integer numValueOf2 = Integer.valueOf(cronetTaskResult2.statusCode);
        Long lValueOf = Long.valueOf(this.f278786d.totalReceiveByte);
        f fVar = this.f278787e.f278790c;
        m2.j("MicroMsg.AppBrandDownloadWorker", "onCronetTaskCompleted errorCode:%d,errorMsg:%s,statusCode:%d,totalReceiveByte:%d,taskid:%s,CronetRequestId:%s", numValueOf, str, numValueOf2, lValueOf, fVar.f278808v, fVar.f278810x);
        if (this.f278786d.errorCode != 0) {
            if (this.f278787e.f278790c.f278797h) {
                m2.e("MicroMsg.AppBrandDownloadWorker", "cronet onCronetTaskCompleted downloadFile fail already callback", null);
                return;
            }
            this.f278787e.f278790c.f278797h = true;
            f fVar2 = this.f278787e.f278790c;
            fVar2.f278795f.d(fVar2.f278799m, fVar2.f278798i, "download fail:" + this.f278786d.errorCode + ":" + this.f278786d.errorMsg, 600001);
            h1 h1Var = (h1) uc.f.d(h1.class, true);
            String appId = this.f278787e.f278790c.f278794e.getAppId();
            f fVar3 = this.f278787e.f278790c;
            ((q91.e) h1Var).b(appId, fVar3.f278811y, "GET", fVar3.f278798i, 0L, (long) i16, i17, 2, fVar3.c(), System.currentTimeMillis(), this.f278787e.f278790c.f278799m, "");
            j0.D(1197L, 11L, 1L);
            j0.D(1197L, 13L, System.currentTimeMillis() - this.f278787e.f278790c.f278807u);
            return;
        }
        this.f278787e.f278790c.getClass();
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1197L, (i17 < 100 || i17 >= 200) ? 200 == i17 ? 21 : (i17 <= 200 || i17 >= 300) ? 302 == i17 ? 23 : (i17 < 300 || i17 >= 400) ? 404 == i17 ? 25 : (i17 < 400 || i17 >= 500) ? i17 >= 500 ? 27 : 28 : 26 : 24 : 22 : 20, 1L, false);
        String strE = "";
        for (Map.Entry<String, String> entry : this.f278786d.getHeaderMap().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key.equalsIgnoreCase("Content-Type") || key.equalsIgnoreCase("content-type")) {
                f fVar4 = this.f278787e.f278790c;
                strE = fVar4.e(value, fVar4.f278798i);
            }
        }
        if (i17 != 200 && j0.y(i17)) {
            String str2 = this.f278786d.newLocation;
            if (!TextUtils.isEmpty(str2)) {
                f fVar5 = this.f278787e.f278790c;
                int i18 = fVar5.f278793d;
                int i19 = i18 - 1;
                fVar5.f278793d = i19;
                if (i18 > 0) {
                    m2.j("MicroMsg.AppBrandDownloadWorker", "redirect(%d) URL(%s) to URL(%s)", Integer.valueOf(i19), this.f278787e.f278790c.f278798i, str2);
                    f fVar6 = this.f278787e.f278790c;
                    fVar6.f278798i = str2;
                    fVar6.run();
                    return;
                }
                m2.s("MicroMsg.AppBrandDownloadWorker", "reach the max redirect count(%d)", 15);
                if (this.f278787e.f278790c.f278797h) {
                    m2.e("MicroMsg.AppBrandDownloadWorker", "cronet onCronetTaskCompleted max redirect already callback", null);
                    return;
                }
                this.f278787e.f278790c.f278797h = true;
                f fVar7 = this.f278787e.f278790c;
                if (fVar7.E) {
                    fVar7.f278795f.b(fVar7.f278799m, strE, fVar7.f278798i, i17, 0L, j0.k(this.f278786d.webPageProfile));
                } else {
                    fVar7.f278795f.b(fVar7.f278799m, strE, fVar7.f278798i, i17, 0L, null);
                }
                h1 h1Var2 = (h1) uc.f.d(h1.class, true);
                String appId2 = this.f278787e.f278790c.f278794e.getAppId();
                f fVar8 = this.f278787e.f278790c;
                ((q91.e) h1Var2).b(appId2, fVar8.f278811y, "GET", fVar8.f278798i, 0L, i16, i17, 1, fVar8.c(), System.currentTimeMillis(), this.f278787e.f278790c.f278799m, strE);
                j0.D(1197L, 10L, 1L);
                j0.D(1197L, 12L, System.currentTimeMillis() - this.f278787e.f278790c.f278807u);
                return;
            }
        }
        String str3 = strE;
        if (this.f278787e.f278790c.f278797h) {
            m2.e("MicroMsg.AppBrandDownloadWorker", "cronet onCronetTaskCompleted already callback", null);
            return;
        }
        this.f278787e.f278790c.f278797h = true;
        if (this.f278787e.f278790c.f278796g) {
            f fVar9 = this.f278787e.f278790c;
            if (fVar9.E) {
                fVar9.f278795f.b(fVar9.f278799m, str3, fVar9.f278798i, i17, i16, j0.k(this.f278786d.webPageProfile));
            } else {
                fVar9.f278795f.b(fVar9.f278799m, str3, fVar9.f278798i, i17, i16, null);
            }
            f fVar10 = this.f278787e.f278790c;
            long j16 = this.f278786d.totalReceiveByte;
            long jC = fVar10.c();
            fVar10.getClass();
            if (j16 <= 0 || jC <= 0) {
                m2.j("MicroMsg.AppBrandDownloadWorker", "reportCronetSpeed len:%d, time:%d return", Long.valueOf(j16), Long.valueOf(jC));
            } else {
                j0.D(1197L, w4.o(a3.f181960a) ? 30 : w4.p(a3.f181960a) ? 31 : w4.q(a3.f181960a) ? 32 : w4.y(a3.f181960a) ? 33 : 34, (long) ((j16 / jC) * 0.9765625d));
            }
            this.f278787e.f278789b.getClass();
        } else {
            f fVar11 = this.f278787e.f278790c;
            fVar11.f278795f.d(fVar11.f278799m, fVar11.f278798i, "force stop", 600004);
        }
        f fVar12 = this.f278787e.f278790c;
        m2.j("MicroMsg.AppBrandDownloadWorker", "cronet download file finished taskid:%s,CronetRequestId:%s,contentType:%s", fVar12.f278808v, fVar12.f278810x, str3);
        f fVar13 = this.f278787e.f278790c;
        fVar13.f278795f.e(fVar13.f278808v);
        h1 h1Var3 = (h1) uc.f.d(h1.class, true);
        String appId3 = this.f278787e.f278790c.f278794e.getAppId();
        f fVar14 = this.f278787e.f278790c;
        ((q91.e) h1Var3).b(appId3, fVar14.f278811y, "GET", fVar14.f278798i, 0L, i16, i17, 1, fVar14.c(), System.currentTimeMillis(), this.f278787e.f278790c.f278799m, str3);
        j0.D(1197L, 10L, 1L);
        j0.D(1197L, 12L, System.currentTimeMillis() - this.f278787e.f278790c.f278807u);
    }
}
