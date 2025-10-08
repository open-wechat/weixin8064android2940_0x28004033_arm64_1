package com.tencent.mm.plugin.appbrand.launching;

import android.util.Pair;
import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public abstract class pb extends db {
    public static final Map F = new ConcurrentHashMap(1);
    public final AppBrandRuntimeReloadReportBundle A;
    public final boolean B;
    public final String C;
    public final boolean D;
    public final boolean E;

    /* renamed from: h */
    public final String f80043h;

    /* renamed from: i */
    public final int f80044i;

    /* renamed from: m */
    public final int f80045m;

    /* renamed from: n */
    public final ICommLibReader f80046n;

    /* renamed from: o */
    public final int f80047o;

    /* renamed from: p */
    public final int f80048p;

    /* renamed from: q */
    public final String f80049q;

    /* renamed from: r */
    public final AppBrandLaunchReferrer f80050r;

    /* renamed from: s */
    public final String f80051s;

    /* renamed from: t */
    public final QualitySession f80052t;

    /* renamed from: u */
    public final String f80053u;

    /* renamed from: v */
    public final AppBrandLaunchFromNotifyReferrer f80054v;

    /* renamed from: w */
    public final String f80055w;

    /* renamed from: x */
    public final com.tencent.luggage.sdk.launching.p f80056x;

    /* renamed from: y */
    public final int f80057y;

    /* renamed from: z */
    public final int f80058z;

    public pb(String str, int i16, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, int i17, int i18, String str2, AppBrandLaunchReferrer appBrandLaunchReferrer, String str3, ICommLibReader iCommLibReader, QualitySession qualitySession, String str4, AppBrandLaunchFromNotifyReferrer appBrandLaunchFromNotifyReferrer, String str5, com.tencent.luggage.sdk.launching.p pVar, int i19, int i26, AppBrandRuntimeReloadReportBundle appBrandRuntimeReloadReportBundle, boolean z16, String str6, boolean z17, boolean z18) {
        this.f80043h = str;
        this.f80044i = i16;
        this.f80045m = com.tencent.mm.plugin.appbrand.appcache.g0.b(i16) ? wxaAttributes$WxaVersionInfo.f73023d : 0;
        this.f80047o = i17;
        this.f80048p = i18;
        this.f80049q = str2;
        this.f80050r = appBrandLaunchReferrer;
        this.f80051s = str3;
        this.f80053u = str4;
        this.f80054v = appBrandLaunchFromNotifyReferrer;
        this.f80055w = str5;
        this.f80056x = pVar;
        this.f80057y = i19;
        this.f80058z = i26;
        this.A = appBrandRuntimeReloadReportBundle;
        this.f80046n = iCommLibReader;
        this.f80052t = qualitySession;
        this.B = z16;
        this.C = str6;
        this.D = z17;
        this.E = z18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:398:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0340 A[Catch: all -> 0x04fb, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x04fb, blocks: (B:402:0x0301, B:419:0x0340), top: B:623:0x0301 }] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x08c0 A[Catch: Exception -> 0x08d4, TryCatch #5 {Exception -> 0x08d4, blocks: (B:601:0x0884, B:603:0x08c0, B:604:0x08c2), top: B:625:0x0884 }] */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0884 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:630:0x039c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.pb.call():java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public String f() {
        return "MicroMsg.AppBrand.PrepareStepCheckLaunchInfo";
    }

    public final Pair i(String str, CountDownLatch countDownLatch) throws InterruptedException {
        boolean zAwait;
        int i16;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) F;
        concurrentHashMap.put(str, countDownLatch);
        while (true) {
            try {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "commLibCheckLatch await timeout: 5s", null);
                zAwait = countDownLatch.await(5L, TimeUnit.SECONDS);
                ICommLibReader iCommLibReaderA = e7.a();
                if (iCommLibReaderA == null) {
                    iCommLibReaderA = com.tencent.mm.plugin.appbrand.appcache.p7.a();
                }
                if (iCommLibReaderA != null && !(iCommLibReaderA instanceof AssetReader)) {
                    i16 = iCommLibReaderA.i();
                    break;
                }
                if (zAwait) {
                    i16 = 0;
                    break;
                }
            } catch (InterruptedException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "exception: " + e16, null);
                concurrentHashMap.remove(str);
                throw e16;
            }
        }
        concurrentHashMap.remove(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "commLibCheckLatch awaitResult: %b, updatedCommLibVersionInLaunch: %d", Boolean.valueOf(zAwait), Integer.valueOf(i16));
        return new Pair(Boolean.valueOf(zAwait), Integer.valueOf(i16));
    }
}
