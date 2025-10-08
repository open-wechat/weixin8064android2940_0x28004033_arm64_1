package nr3;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public abstract class x3 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f313917a = new HashSet();

    public static void a(rt3.a aVar, Object obj, List list, PBool pBool, PBool pBool2) {
        SnsMethodCalculate.markStartTimeMs("doDetectClickInfoWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        List listB = aVar.b(obj);
        if (listB == null) {
            SnsMethodCalculate.markEndTimeMs("doDetectClickInfoWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            return;
        }
        StringBuilder sb6 = new StringBuilder("handleClickInfoWeApp, clickInfo.size=");
        ArrayList arrayList = (ArrayList) listB;
        sb6.append(arrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", sb6.toString(), null);
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                rt3.f fVar = (rt3.f) it.next();
                Objects.toString(fVar);
                if (fVar instanceof rt3.c) {
                    rt3.c cVar = (rt3.c) fVar;
                    w3 w3VarC = c(cVar.c(), list, pBool, pBool2);
                    if (w3VarC != null) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1911, 9);
                        com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", "find weAppName=" + w3VarC.f313904a + ", weAppType=" + w3VarC.f313906c + ", logInfo=" + cVar.a(), null);
                    }
                }
            }
        } catch (Throwable th6) {
            pw3.p.c("TimelineAdPreloader handleClickInfoWeApp", th6);
        }
        SnsMethodCalculate.markEndTimeMs("doDetectClickInfoWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
    }

    public static void b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("doPreloadWeAppPkg", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("doPreloadWeAppPkg", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            return;
        }
        String str3 = str + "_" + str2;
        HashSet hashSet = f313917a;
        synchronized (hashSet) {
            try {
                if (hashSet.contains(str3)) {
                    com.tencent.mm.sdk.platformtools.m2.s("AdWeAppPreloader", "doPreloadWeAppPkg, already preloaded, key=" + str3, null);
                    SnsMethodCalculate.markEndTimeMs("doPreloadWeAppPkg", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
                    return;
                }
                hashSet.add(str3);
                com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", "doPreloadWeAppPkg, key=" + str3, null);
                ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).l4(str, null, str2, 5);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 45);
                SnsMethodCalculate.markEndTimeMs("doPreloadWeAppPkg", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("doPreloadWeAppPkg", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
                throw th6;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static nr3.w3 c(com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo r16, java.util.List r17, com.tencent.mm.pointers.PBool r18, com.tencent.mm.pointers.PBool r19) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.x3.c(com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo, java.util.List, com.tencent.mm.pointers.PBool, com.tencent.mm.pointers.PBool):nr3.w3");
    }

    public static w3 d(nx3.d0 d0Var) {
        js3.c cVar;
        SnsMethodCalculate.markStartTimeMs("getWeAppInfoFromComponent", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        if (d0Var instanceof nx3.o) {
            nx3.o oVar = (nx3.o) d0Var;
            if (oVar != null && !TextUtils.isEmpty(oVar.f315198s1)) {
                w3 w3Var = new w3(oVar.f315198s1, oVar.f315199t1, oVar.f315200u1);
                SnsMethodCalculate.markEndTimeMs("getWeAppInfoFromComponent", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
                return w3Var;
            }
        } else if ((d0Var instanceof js3.c) && (cVar = (js3.c) d0Var) != null) {
            SnsMethodCalculate.markStartTimeMs("getWeAppUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
            SnsMethodCalculate.markEndTimeMs("getWeAppUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
            String str = cVar.f283935w1;
            if (!TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markStartTimeMs("getWeAppUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
                SnsMethodCalculate.markEndTimeMs("getWeAppUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
                SnsMethodCalculate.markStartTimeMs("getWeAppPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
                SnsMethodCalculate.markEndTimeMs("getWeAppPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
                SnsMethodCalculate.markStartTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
                SnsMethodCalculate.markEndTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingDoubleLinkInfo");
                w3 w3Var2 = new w3(str, cVar.f283936x1, cVar.f283937y1);
                SnsMethodCalculate.markEndTimeMs("getWeAppInfoFromComponent", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
                return w3Var2;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getWeAppInfoFromComponent", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        return null;
    }

    public static void e(SnsInfo snsInfo, List list, PBool pBool, PBool pBool2) {
        SnsMethodCalculate.markStartTimeMs("handleClickInfoWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("handleClickInfoWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            return;
        }
        rt3.a aVar = new rt3.a();
        aVar.e(new u3());
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a(aVar, snsInfo.getAdXml(), list, pBool, pBool2);
        a(aVar, snsInfo.getAdInfo(), list, pBool, pBool2);
        com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", "handleClickInfoWeApp, totalCost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        SnsMethodCalculate.markEndTimeMs("handleClickInfoWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
    }

    public static void f(nx3.d0 d0Var, ArrayList arrayList) {
        w3 w3VarD;
        SnsMethodCalculate.markStartTimeMs("parseComponentWeAppInfo", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        try {
            if (mx3.z0.s(d0Var.f315134q)) {
                List listA = d0Var.a();
                if (listA != null) {
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        f((nx3.d0) it.next(), arrayList);
                    }
                }
                w3VarD = null;
            } else {
                w3VarD = d0Var instanceof nx3.j0 ? d(((nx3.j0) d0Var).P) : d0Var instanceof js3.l ? d(((js3.l) d0Var).I) : d(d0Var);
            }
            if (w3VarD != null && !arrayList.contains(w3VarD)) {
                arrayList.add(w3VarD);
            }
            arrayList.size();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdWeAppPreloader", "parseComponentWeAppInfo exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("parseComponentWeAppInfo", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
    }

    public static void g(List list, boolean z16, boolean z17, boolean z18) {
        String strH;
        SnsMethodCalculate.markStartTimeMs("startPreloadWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("AdWeAppPreloader", "startPreloadWeApp, list is empty", null);
            SnsMethodCalculate.markEndTimeMs("startPreloadWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w3 w3Var = (w3) it.next();
            if (!TextUtils.isEmpty(w3Var.f313904a)) {
                String str = w3Var.f313904a;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("startPreloadWeApp, preloadWeAppPkg=");
        sb6.append(z16);
        sb6.append(", hasWeGame=");
        sb6.append(z17);
        sb6.append(", hasWeApp=");
        sb6.append(z18);
        sb6.append(", weAppUserName=");
        SnsMethodCalculate.markStartTimeMs("list2Str", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        if (arrayList.size() > 0) {
            strH = ym5.l.h(arrayList, ",");
            SnsMethodCalculate.markEndTimeMs("list2Str", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
        } else {
            SnsMethodCalculate.markEndTimeMs("list2Str", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            strH = "";
        }
        sb6.append(strH);
        com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", sb6.toString(), null);
        if (z18) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ng(com.tencent.mm.plugin.appbrand.service.r5.f83598v);
                com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", "startPreloadWeApp->preloadEnvForMiniProgram, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdWeAppPreloader", "startPreloadWeApp->preloadEnvForMiniProgram, exp=" + th6.toString(), null);
            }
        }
        if (z17) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).p7(com.tencent.mm.plugin.appbrand.service.r5.f83598v);
                com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", "startPreloadWeApp->preloadEnvForMiniGame, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis2), null);
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.e("AdWeAppPreloader", "startPreloadWeApp->preloadEnvForMiniGame, exp=" + th7.toString(), null);
            }
        }
        try {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).Z4(arrayList, com.tencent.mm.plugin.appbrand.service.r5.f83598v);
            com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", "startPreloadWeApp->batchSyncWxaAttr, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis3), null);
        } catch (Throwable th8) {
            com.tencent.mm.sdk.platformtools.m2.e("AdWeAppPreloader", "startPreloadWeApp->batchSyncWxaAttr, exp=" + th8.toString(), null);
        }
        if (z16) {
            try {
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    w3 w3Var2 = (w3) it5.next();
                    b(w3Var2.f313904a, w3Var2.f313905b);
                }
                com.tencent.mm.sdk.platformtools.m2.j("AdWeAppPreloader", "startPreloadWeApp->preloadWeAppPkg, timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis4), null);
            } catch (Throwable th9) {
                com.tencent.mm.sdk.platformtools.m2.e("AdWeAppPreloader", "startPreloadWeApp->preloadWeAppPkg, exp=" + th9.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("startPreloadWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
    }
}
