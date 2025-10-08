package ka1;

import android.text.TextUtils;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import ia1.b0;
import ia1.h1;
import ia1.j0;
import java.io.IOException;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CronetLogic.CronetTaskResult f287912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f287913e;

    public b(c cVar, CronetLogic.CronetTaskResult cronetTaskResult) {
        this.f287913e = cVar;
        this.f287912d = cronetTaskResult;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        boolean z16;
        Class cls;
        Class cls2;
        int i16;
        CronetLogic.CronetTaskResult cronetTaskResult = this.f287912d;
        long j16 = cronetTaskResult.totalReceiveByte;
        int i17 = cronetTaskResult.statusCode;
        Integer numValueOf = Integer.valueOf(cronetTaskResult.errorCode);
        CronetLogic.CronetTaskResult cronetTaskResult2 = this.f287912d;
        String str = cronetTaskResult2.errorMsg;
        Integer numValueOf2 = Integer.valueOf(cronetTaskResult2.statusCode);
        Long lValueOf = Long.valueOf(this.f287912d.totalReceiveByte);
        e eVar = this.f287913e.f287916c;
        m2.j("MicroMsg.AppBrandNetworkUploadWorker", "onCronetTaskCompleted errorCode:%d,errorMsg:%s,statusCode:%d,totalReceiveByte:%d,taskid:%s,CronetRequestId:%s", numValueOf, str, numValueOf2, lValueOf, eVar.f287935w, eVar.f287937y);
        if (this.f287912d.errorCode != 0) {
            if (this.f287913e.f287916c.f287923h) {
                m2.e("MicroMsg.AppBrandNetworkUploadWorker", "cronet onCronetTaskCompleted uploadFile fail already callback", null);
                return;
            }
            this.f287913e.f287916c.f287923h = true;
            e eVar2 = this.f287913e.f287916c;
            f fVar = eVar2.f287921f;
            ((b0) fVar).a(eVar2.f287927o, eVar2.f287925m, "upload fail:" + this.f287912d.errorCode + ":" + this.f287912d.errorMsg, 600001);
            h1 h1Var = (h1) uc.f.d(h1.class, true);
            String appId = this.f287913e.f287916c.f287920e.getAppId();
            e eVar3 = this.f287913e.f287916c;
            String str2 = eVar3.B;
            String str3 = eVar3.f287925m;
            CronetLogic.CronetTaskResult cronetTaskResult3 = this.f287912d;
            ((q91.e) h1Var).b(appId, str2, "POST", str3, cronetTaskResult3.totalSendByte, cronetTaskResult3.totalReceiveByte, i17, 2, eVar3.b(), System.currentTimeMillis(), null, this.f287913e.f287916c.f287928p);
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, 11L, 1L, false);
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, 13L, System.currentTimeMillis() - this.f287913e.f287916c.f287934v, false);
            int i18 = w4.i(a3.f181960a);
            if (i18 == -1) {
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, 7L, 1L, false);
            }
            m2.j("MicroMsg.AppBrandNetworkUploadWorker", "cronet uploadFile fail ret:%d", Integer.valueOf(i18));
            return;
        }
        this.f287913e.f287916c.getClass();
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, (i17 < 100 || i17 >= 200) ? 200 == i17 ? 21 : (i17 <= 200 || i17 >= 300) ? 302 == i17 ? 23 : (i17 < 300 || i17 >= 400) ? 404 == i17 ? 25 : (i17 < 400 || i17 >= 500) ? i17 >= 500 ? 27 : 28 : 26 : 24 : 22 : 20, 1L, false);
        if (i17 != 200 && j0.y(i17)) {
            String str4 = this.f287912d.newLocation;
            if (!TextUtils.isEmpty(str4)) {
                e eVar4 = this.f287913e.f287916c;
                int i19 = eVar4.f287919d;
                int i26 = i19 - 1;
                eVar4.f287919d = i26;
                if (i19 > 0) {
                    m2.j("MicroMsg.AppBrandNetworkUploadWorker", "redirect(%d) URL(%s) to URL(%s)", Integer.valueOf(i26), this.f287913e.f287916c.f287925m, str4);
                    e eVar5 = this.f287913e.f287916c;
                    eVar5.f287925m = str4;
                    eVar5.run();
                    return;
                }
                m2.s("MicroMsg.AppBrandNetworkUploadWorker", "reach the max redirect count(%d)", 15);
                if (this.f287913e.f287916c.f287923h) {
                    m2.e("MicroMsg.AppBrandNetworkUploadWorker", "cronet onCronetTaskCompleted max redirect already callback", null);
                    return;
                }
                this.f287913e.f287916c.f287923h = true;
                e eVar6 = this.f287913e.f287916c;
                if (eVar6.G) {
                    ((b0) eVar6.f287921f).c(eVar6.f287927o, eVar6.f287925m, "reach the max redirect count 15", i17, 0L, j0.k(this.f287912d.webPageProfile));
                } else {
                    ((b0) eVar6.f287921f).c(eVar6.f287927o, eVar6.f287925m, "reach the max redirect count 15", i17, 0L, null);
                }
                h1 h1Var2 = (h1) uc.f.d(h1.class, true);
                String appId2 = this.f287913e.f287916c.f287920e.getAppId();
                e eVar7 = this.f287913e.f287916c;
                String str5 = eVar7.B;
                String str6 = eVar7.f287925m;
                CronetLogic.CronetTaskResult cronetTaskResult4 = this.f287912d;
                ((q91.e) h1Var2).b(appId2, str5, "POST", str6, cronetTaskResult4.totalSendByte, cronetTaskResult4.totalReceiveByte, i17, 1, eVar7.b(), System.currentTimeMillis(), null, this.f287913e.f287916c.f287928p);
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, 10L, 1L, false);
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, 12L, System.currentTimeMillis() - this.f287913e.f287916c.f287934v, false);
                return;
            }
        }
        if (this.f287913e.f287916c.f287923h) {
            m2.e("MicroMsg.AppBrandNetworkUploadWorker", "cronet onCronetTaskCompleted already callback", null);
            return;
        }
        this.f287913e.f287916c.f287923h = true;
        if (this.f287913e.f287916c.f287922g) {
            e eVar8 = this.f287913e.f287916c;
            if (eVar8.G) {
                z16 = true;
                cls = com.tencent.mm.plugin.appbrand.profile.a.class;
                cls2 = h1.class;
                i16 = i17;
                ((b0) eVar8.f287921f).c(eVar8.f287927o, eVar8.f287925m, this.f287912d.getDataString(), i17, j16, j0.k(this.f287912d.webPageProfile));
            } else {
                z16 = true;
                cls = com.tencent.mm.plugin.appbrand.profile.a.class;
                cls2 = h1.class;
                i16 = i17;
                ((b0) eVar8.f287921f).c(eVar8.f287927o, eVar8.f287925m, this.f287912d.getDataString(), i16, j16, null);
            }
            e eVar9 = this.f287913e.f287916c;
            long j17 = this.f287912d.totalSendByte;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f287913e.f287916c.f287934v;
            eVar9.getClass();
            if (j17 <= 0 || jCurrentTimeMillis <= 0) {
                m2.j("MicroMsg.AppBrandNetworkUploadWorker", "reportCronetSpeed len:%d, time:%d return", Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis));
            } else {
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls, z16))).c(1791L, w4.o(a3.f181960a) ? 30 : w4.p(a3.f181960a) ? 31 : w4.q(a3.f181960a) ? 32 : w4.y(a3.f181960a) ? 33 : 34, (long) ((j17 / jCurrentTimeMillis) * 0.9765625d), false);
            }
            this.f287913e.f287915b.getClass();
        } else {
            z16 = true;
            cls = com.tencent.mm.plugin.appbrand.profile.a.class;
            cls2 = h1.class;
            i16 = i17;
            e eVar10 = this.f287913e.f287916c;
            ((b0) eVar10.f287921f).a(eVar10.f287927o, eVar10.f287925m, "force stop", 600004);
        }
        e eVar11 = this.f287913e.f287916c;
        m2.j("MicroMsg.AppBrandNetworkUploadWorker", "cronet upload file finished taskid:%s,CronetRequestId:%s,filename: %s", eVar11.f287935w, eVar11.f287937y, eVar11.f287927o);
        e eVar12 = this.f287913e.f287916c;
        ((b0) eVar12.f287921f).b(eVar12.f287935w);
        h1 h1Var3 = (h1) uc.f.d(cls2, z16);
        String appId3 = this.f287913e.f287916c.f287920e.getAppId();
        e eVar13 = this.f287913e.f287916c;
        String str7 = eVar13.B;
        String str8 = eVar13.f287925m;
        CronetLogic.CronetTaskResult cronetTaskResult5 = this.f287912d;
        q91.e eVar14 = (q91.e) h1Var3;
        Class cls3 = cls;
        boolean z17 = z16;
        eVar14.b(appId3, str7, "POST", str8, cronetTaskResult5.totalSendByte, cronetTaskResult5.totalReceiveByte, i16, 1, eVar13.b(), System.currentTimeMillis(), null, this.f287913e.f287916c.f287928p);
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls3, z17))).c(1791L, 10L, 1L, false);
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls3, z17))).c(1791L, 12L, System.currentTimeMillis() - this.f287913e.f287916c.f287934v, false);
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls3, z17))).c(1800L, 3L, System.currentTimeMillis() - this.f287913e.f287916c.A, false);
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls3, z17))).c(1800L, 1L, 1L, false);
    }
}
