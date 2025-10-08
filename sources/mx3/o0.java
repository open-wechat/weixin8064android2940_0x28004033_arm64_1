package mx3;

import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.autogen.events.OpenCanvasEvent;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ln;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import nr3.c5;

/* loaded from: classes4.dex */
public class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f307611a = new ConcurrentLinkedQueue();

    /* renamed from: b, reason: collision with root package name */
    public final j1 f307612b;

    /* renamed from: c, reason: collision with root package name */
    public sq3.b f307613c;

    /* renamed from: d, reason: collision with root package name */
    public int f307614d;

    public o0() {
        j0 j0Var = new j0(this);
        j1 j1Var = new j1("landingPage");
        this.f307612b = j1Var;
        SnsMethodCalculate.markStartTimeMs("setAdPreloadAnnoListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdPreloadAnnoProcessor");
        j1Var.f307581b = j0Var;
        SnsMethodCalculate.markEndTimeMs("setAdPreloadAnnoListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdPreloadAnnoProcessor");
    }

    public static void a(o0 o0Var, String str) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        synchronized (o0Var) {
            SnsMethodCalculate.markStartTimeMs("removeDownloadedUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            o0Var.f307611a.remove(str);
            SnsMethodCalculate.markEndTimeMs("removeDownloadedUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public static void c(long j16, boolean z16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        OpenCanvasEvent openCanvasEvent = new OpenCanvasEvent();
        ln lnVar = openCanvasEvent.f51938g;
        lnVar.f213525a = j16 + "";
        lnVar.f213530f = 0;
        lnVar.f213527c = 1;
        lnVar.f213528d = 0;
        lnVar.f213533i = z16 ? 1 : 0;
        lnVar.f213529e = 0;
        if (str2 != null) {
            lnVar.f213532h = str2;
        }
        if (str != null) {
            lnVar.f213531g = str;
        }
        openCanvasEvent.e();
        SnsMethodCalculate.markEndTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public static void d(nx3.d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("doPreloadTextStatusResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        if (d0Var instanceof js3.b0) {
            AdLandingPagesProxy.getInstance().doPreloadTextStatusResource((js3.b0) d0Var);
        }
        SnsMethodCalculate.markEndTimeMs("doPreloadTextStatusResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public static synchronized o0 g() {
        o0 o0Var;
        SnsMethodCalculate.markStartTimeMs("getInstanse", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        o0Var = new o0();
        SnsMethodCalculate.markEndTimeMs("getInstanse", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        return o0Var;
    }

    public static Pair h(int i16) {
        Pair pairI;
        int[] iArrL;
        int[] iArrL2;
        SnsMethodCalculate.markStartTimeMs("getPreloadLimit", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        boolean zY = w4.y(a3.f181960a);
        if (!zY) {
            switch (i16) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 6:
                case 7:
                case 8:
                    SnsMethodCalculate.markStartTimeMs("getMobilePreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                    try {
                        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_ad_landing_page_normal_preload_mobile_cfg, "2|3", true);
                        m2.j("AdLandingPageResPreloader", "adVideoPreload, getMobilePreloadConfig, config=" + strFa, null);
                        iArrL = l(strFa);
                    } catch (Throwable th6) {
                        m2.e("AdLandingPageResPreloader", "getMobilePreloadConfig, exp=" + th6.toString(), null);
                    }
                    if (iArrL != null && iArrL.length == 2) {
                        Pair pair = new Pair(Integer.valueOf(iArrL[0]), Integer.valueOf(iArrL[1]));
                        SnsMethodCalculate.markEndTimeMs("getMobilePreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                        pairI = pair;
                        break;
                    } else {
                        m2.j("AdLandingPageResPreloader", "adVideoPreload, getMobilePreloadConfig, use default", null);
                        Pair pair2 = new Pair(2, 3);
                        SnsMethodCalculate.markEndTimeMs("getMobilePreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                        pairI = pair2;
                        break;
                    }
                    break;
                case 4:
                case 5:
                    pairI = i();
                    break;
                default:
                    pairI = i();
                    break;
            }
        } else if (i16 == 4 || i16 == 5) {
            pairI = i();
        } else {
            SnsMethodCalculate.markStartTimeMs("getWifiPreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            try {
                String strFa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_ad_landing_page_normal_preload_wifi_cfg, "1000|1000", true);
                m2.j("AdLandingPageResPreloader", "adVideoPreload, getWifiPreloadConfig, config=" + strFa2, null);
                iArrL2 = l(strFa2);
            } catch (Throwable th7) {
                m2.e("AdLandingPageResPreloader", "getWifiPreloadConfig, exp=" + th7.toString(), null);
            }
            if (iArrL2 == null || iArrL2.length != 2) {
                m2.j("AdLandingPageResPreloader", "adVideoPreload, getWifiPreloadConfig, use default", null);
                pairI = new Pair(1000, 1000);
                SnsMethodCalculate.markEndTimeMs("getWifiPreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            } else {
                pairI = new Pair(Integer.valueOf(iArrL2[0]), Integer.valueOf(iArrL2[1]));
                SnsMethodCalculate.markEndTimeMs("getWifiPreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            }
        }
        m2.j("AdLandingPageResPreloader", "adVideoPreload, landingpage, getPreloadLimit, isWifi=" + zY + ", scene=" + i16 + ", pageLimit=" + pairI.first + ", resCount=" + pairI.second, null);
        SnsMethodCalculate.markEndTimeMs("getPreloadLimit", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        return pairI;
    }

    public static Pair i() {
        SnsMethodCalculate.markStartTimeMs("getSharePreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        try {
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_ad_landing_page_share_preload_cfg, "1|2", true);
            m2.j("AdLandingPageResPreloader", "adVideoPreload, getSharePreloadConfig, config=" + strFa, null);
            int[] iArrL = l(strFa);
            if (iArrL != null && iArrL.length == 2) {
                Pair pair = new Pair(Integer.valueOf(iArrL[0]), Integer.valueOf(iArrL[1]));
                SnsMethodCalculate.markEndTimeMs("getSharePreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                return pair;
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageResPreloader", "getSharePreloadConfig, exp=" + th6.toString(), null);
        }
        m2.j("AdLandingPageResPreloader", "adVideoPreload, getSharePreloadConfig, use default", null);
        Pair pair2 = new Pair(1, 2);
        SnsMethodCalculate.markEndTimeMs("getSharePreloadConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        return pair2;
    }

    public static int[] l(String str) {
        SnsMethodCalculate.markStartTimeMs("parseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        try {
        } catch (Throwable th6) {
            m2.e("AdLandingPageResPreloader", "parseConfig, cfg=" + str + ", exp=" + th6.toString(), null);
        }
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            return null;
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit != null && strArrSplit.length == 2) {
            int i16 = Integer.parseInt(strArrSplit[1]);
            int[] iArr = {Integer.parseInt(strArrSplit[0]), i16};
            if (iArr[0] < 0 || i16 < 0) {
                SnsMethodCalculate.markEndTimeMs("parseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                return null;
            }
            SnsMethodCalculate.markEndTimeMs("parseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            return iArr;
        }
        SnsMethodCalculate.markEndTimeMs("parseConfig", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        return null;
    }

    public static void n(String str, int i16, nx3.d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("preloadComponentJumpOutInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        if (d0Var == null) {
            SnsMethodCalculate.markEndTimeMs("preloadComponentJumpOutInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z0.s(d0Var.f315134q)) {
                List listA = d0Var.a();
                if (listA != null) {
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        n(str, i16, (nx3.d0) it.next());
                    }
                }
            } else if (d0Var instanceof nx3.j0) {
                nx3.j0 j0Var = (nx3.j0) d0Var;
                d(j0Var.P);
                c5.g(str, i16, j0Var.P);
            } else if (d0Var instanceof js3.l) {
                js3.l lVar = (js3.l) d0Var;
                d(lVar.I);
                c5.g(str, i16, lVar.I);
            } else {
                d(d0Var);
                c5.g(str, i16, d0Var);
            }
            m2.j("AdLandingPageResPreloader", "preloadComponentInfo, type = " + d0Var.f315134q + ", subType = " + d0Var.f315133p + ", costTime = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Throwable th6) {
            m2.e("AdLandingPageResPreloader", "preloadComponentInfo exp = " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("preloadComponentJumpOutInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public final void b(nx3.g0 g0Var) {
        SnsMethodCalculate.markStartTimeMs("checkPreloadRandomPickCardRes", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        if (g0Var == null || g0Var.F == null) {
            SnsMethodCalculate.markEndTimeMs("checkPreloadRandomPickCardRes", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            return;
        }
        m2.j("AdLandingPageResPreloader", "checkPreloadRandomPickCardRes", null);
        rr3.u uVar = g0Var.F;
        if (bv3.b0.e(uVar.cardItemList)) {
            if (!TextUtils.isEmpty(uVar.backgroundImageUrl)) {
                m(uVar.backgroundImageUrl, "landingpage_randomPickCard-item-background");
            }
            for (rr3.s sVar : uVar.cardItemList) {
                if (!TextUtils.isEmpty(sVar.imageUrl)) {
                    m(sVar.imageUrl, "landingpage_randomPickCard-item-img");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkPreloadRandomPickCardRes", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public final void e(String str, String str2, int i16) {
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("doStartPreDownloadResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        try {
            x0 x0Var = new x0(str, str2);
            LinkedList linkedList = x0Var.f307661a;
            nx3.j0 j0Var = x0Var.f307662b;
            Pair pairH = h(i16);
            int iIntValue = ((Integer) pairH.first).intValue();
            int iIntValue2 = ((Integer) pairH.second).intValue();
            StringBuilder sb6 = new StringBuilder("adVideoPreload, landingpage, startPreDownloadResource, pageLimt=");
            sb6.append(iIntValue);
            sb6.append(", resLimit=");
            sb6.append(iIntValue2);
            sb6.append(", scene=");
            sb6.append(i16);
            sb6.append(", pageCount=");
            sb6.append(linkedList == null ? 0 : linkedList.size());
            m2.j("AdLandingPageResPreloader", sb6.toString(), null);
            String str3 = x0Var.f307670j;
            if (!TextUtils.isEmpty(str3)) {
                m(str3, "landingpage-globalBackgroundImgUrl");
            }
            uq3.w wVar = x0Var.f307665e;
            j1 j1Var = this.f307612b;
            if (wVar != null) {
                m2.j("AdLandingPageResPreloader", "preload adEggAnimationInfo", null);
                j1Var.a(wVar, null);
                uq3.o oVar = wVar.dropCardAnimInfo;
                if (oVar != null && (arrayList = oVar.f374994a) != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        uq3.n nVar = (uq3.n) it.next();
                        if (!TextUtils.isEmpty(nVar.f374992a)) {
                            m(nVar.f374992a, "adEggAnimationInfo");
                        }
                    }
                }
            }
            if (i16 == 5 || i16 == 4) {
                b(x0Var.f307669i);
            }
            if (linkedList != null && linkedList.size() > 0) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    g0 g0Var = (g0) it5.next();
                    m(g0Var.backgroundCoverUrl, "pageInfo-backgroundCoverUrl");
                    if (iIntValue2 <= 0 || iIntValue <= 0) {
                        break;
                    }
                    Iterator it6 = g0Var.f307531c.iterator();
                    while (it6.hasNext()) {
                        f("adId", (nx3.d0) it6.next());
                        iIntValue2--;
                        if (iIntValue2 <= 0) {
                            break;
                        }
                    }
                    iIntValue--;
                    SnsMethodCalculate.markStartTimeMs("isNeedPreloadFloatComponents", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                    boolean zY = w4.y(a3.f181960a);
                    SnsMethodCalculate.markEndTimeMs("isNeedPreloadFloatComponents", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
                    if (zY) {
                        Map map = g0Var.f307532d;
                        for (String str4 : ((LinkedHashMap) map).keySet()) {
                            m2.j("AdLandingPageResPreloader", "preload floatComponent, cid=" + str4, null);
                            f("adId", (nx3.d0) ((LinkedHashMap) map).get(str4));
                        }
                    }
                }
            }
            if (j0Var != null) {
                m2.j("AdLandingPageResPreloader", "preload floatBarComp", null);
                j1Var.a(j0Var, null);
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageResPreloader", "startPreDownloadResource, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doStartPreDownloadResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public final void f(String str, nx3.d0 d0Var) {
        nx3.g gVar;
        int i16;
        boolean z16;
        boolean z17;
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("downloadLandingPageComponentInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        boolean zS = z0.s(d0Var.f315134q);
        j1 j1Var = this.f307612b;
        if (zS) {
            ArrayList arrayList2 = new ArrayList();
            int i17 = d0Var.f315134q;
            SnsMethodCalculate.markStartTimeMs("isCompentGroupListType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            if (i17 == 101) {
                SnsMethodCalculate.markEndTimeMs("isCompentGroupListType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                z16 = true;
            } else {
                SnsMethodCalculate.markEndTimeMs("isCompentGroupListType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                z16 = false;
            }
            if (z16) {
                arrayList2.addAll(((nx3.r0) d0Var).a());
            } else if (z0.r(d0Var.f315134q)) {
                arrayList2.addAll(((nx3.b0) d0Var).F);
            } else {
                int i18 = d0Var.f315134q;
                SnsMethodCalculate.markStartTimeMs("isComponentLinearLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                if (i18 == 103) {
                    SnsMethodCalculate.markEndTimeMs("isComponentLinearLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    z17 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("isComponentLinearLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    z17 = false;
                }
                if (z17) {
                    arrayList2.addAll(((nx3.e0) d0Var).a());
                } else {
                    int i19 = d0Var.f315134q;
                    SnsMethodCalculate.markStartTimeMs("isComponentFrameLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    if (i19 == 104) {
                        SnsMethodCalculate.markEndTimeMs("isComponentFrameLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                        z = true;
                    } else {
                        SnsMethodCalculate.markEndTimeMs("isComponentFrameLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    }
                    if (z) {
                        arrayList2.addAll(((nx3.c0) d0Var).a());
                    } else if (z0.q(d0Var.f315134q)) {
                        arrayList2.addAll(((js3.f) d0Var).a());
                    }
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                f(str, (nx3.d0) it.next());
            }
            if (z0.q(d0Var.f315134q)) {
                js3.f fVar = (js3.f) d0Var;
                uq3.o oVar = fVar.dropCardAnimInfo;
                if (oVar != null && (arrayList = oVar.f374994a) != null) {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        uq3.n nVar = (uq3.n) it5.next();
                        if (!TextUtils.isEmpty(nVar.f374992a)) {
                            m(nVar.f374992a, fVar.f315125e + "");
                        }
                    }
                }
                j1Var.a(d0Var, null);
            }
        } else {
            int i26 = d0Var.f315125e;
            ConcurrentLinkedQueue concurrentLinkedQueue = this.f307611a;
            if (i26 == 61) {
                if (j()) {
                    nx3.z zVar = (nx3.z) d0Var;
                    m2.j("AdLandingPageResPreloader", "adVideoPreload, landingpage 61_Video, useHttp=" + zVar.S + ", cId=" + d0Var.f315124d, null);
                    nr3.e0.a(zVar, true);
                    if (!k(zVar.F)) {
                        concurrentLinkedQueue.add(zVar.F);
                        if (zVar.S) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 26);
                            t0.e(str, zVar.F, true, 61, 0, new k0(this, zVar));
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 9);
                            t0.f(str, zVar.F, new l0(this, zVar));
                        }
                        if (!((pt.a) ((qt.e) bv4.n0.c(qt.e.class))).aa(new PInt(), new PInt())) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 25);
                        }
                    }
                } else {
                    m2.e("AdLandingPageResPreloader", "adVideoPreload, landingpage forbid 61_Video preload, cid=" + d0Var.f315124d, null);
                }
                j1Var.a(d0Var, null);
            } else if (i26 == 62) {
                m2.j("AdLandingPageResPreloader", "adVideoPreload, landingpage 62_Video, no preload video, cid=" + d0Var.f315124d, null);
                j1Var.a(d0Var, null);
            } else if (i26 == 142) {
                nx3.g gVar2 = (nx3.g) d0Var;
                z = !j() || gVar2.P;
                int iMin = gVar2.Q;
                sq3.b bVar = this.f307613c;
                if (bVar != null && (i16 = bVar.f357980d) > 0) {
                    iMin = Math.min(iMin, i16);
                }
                m2.j("AdLandingPageResPreloader", "adVideoPreload, landingpage 142_Video, forbid=" + z + ", ratio=" + iMin + ", cId=" + d0Var.f315124d, null);
                if (z) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 30);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 29);
                }
                if (iMin > 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 31);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 32);
                }
                if (!z && iMin > 0) {
                    SnsMethodCalculate.markStartTimeMs("isExptGeneralVideoAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
                    SnsMethodCalculate.markEndTimeMs("isExptGeneralVideoAdEnableH265", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
                    String strJ = nr3.e0.j(gVar2.F, true);
                    String strH = nr3.e0.h("AdLandingGeneralVideo_" + strJ.hashCode(), true);
                    String str2 = t0.g() + "AdLandingGeneralVideo_" + strJ.hashCode() + ".mp4";
                    if (k(strJ)) {
                        m2.j("AdLandingPageResPreloader", "isDownloadingUrl, mediaId = " + strH + ", enableH265 = true", null);
                    } else {
                        concurrentLinkedQueue.add(strJ);
                        m2.j("AdLandingPageResPreloader", "landingpage 142_Video, startDownloadingUrl, mediaId = " + strH + ", enableH265 = true, cId=" + d0Var.f315124d, null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 7);
                        AdLandingPagesProxy.getInstance().downloadLandingPageVideo(strH, strJ, str2, 1, true, iMin, true, new m0(this, strJ));
                    }
                }
                j1Var.a(d0Var, null);
            } else if (i26 == 149) {
                try {
                    if (d0Var instanceof js3.u) {
                        js3.u uVar = (js3.u) d0Var;
                        js3.t tVarB = uVar.b();
                        tVarB.getClass();
                        SnsMethodCalculate.markStartTimeMs("getAnimImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
                        String str3 = tVarB.f283994a;
                        SnsMethodCalculate.markEndTimeMs("getAnimImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$RotateAnimInfo");
                        if (!TextUtils.isEmpty(str3)) {
                            m(str3, "halfEggCard_animImg");
                        }
                        SnsMethodCalculate.markStartTimeMs("getBackgroundImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
                        String str4 = uVar.I;
                        SnsMethodCalculate.markEndTimeMs("getBackgroundImgUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo");
                        if (!TextUtils.isEmpty(str4)) {
                            m(str4, "halfEggCard_bkgImg");
                        }
                        String strA = uVar.d().a();
                        if (!TextUtils.isEmpty(strA)) {
                            m(strA, "halfEggCard_preAnimImg");
                        }
                        List listC = uVar.c();
                        if (listC != null) {
                            ArrayList arrayList3 = (ArrayList) listC;
                            if (arrayList3.size() > 0) {
                                Iterator it6 = arrayList3.iterator();
                                while (it6.hasNext()) {
                                    js3.q qVar = (js3.q) it6.next();
                                    qVar.a();
                                    SnsMethodCalculate.markStartTimeMs("getImgCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                                    nx3.d0 d0Var2 = qVar.f283987g;
                                    SnsMethodCalculate.markEndTimeMs("getImgCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                                    SnsMethodCalculate.markStartTimeMs("getVideoCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                                    nx3.d0 d0Var3 = qVar.f283988h;
                                    SnsMethodCalculate.markEndTimeMs("getVideoCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                                    if (d0Var2 != null) {
                                        f("adId", d0Var2);
                                    }
                                    if (d0Var3 != null) {
                                        f("adId", d0Var3);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th6) {
                    m2.e("AdLandingPageResPreloader", "preload AdLandingHalfEggCardContainerInfo exp=" + th6.toString(), null);
                }
            } else {
                if (i26 == 144 && (d0Var instanceof js3.o) && (gVar = ((js3.o) d0Var).G) != null) {
                    f("adId", gVar);
                }
                j1Var.a(d0Var, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("downloadLandingPageComponentInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public final boolean j() {
        sq3.b bVar;
        SnsMethodCalculate.markStartTimeMs("isConfigPreloadVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        int i16 = this.f307614d;
        SnsMethodCalculate.markStartTimeMs("isGestureCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        boolean z16 = i16 == 1 || i16 == 3 || i16 == 7;
        SnsMethodCalculate.markEndTimeMs("isGestureCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        boolean z17 = z16 || (bVar = this.f307613c) == null || !bVar.f357979c;
        SnsMethodCalculate.markEndTimeMs("isConfigPreloadVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        return z17;
    }

    public synchronized boolean k(String str) {
        boolean zContains;
        SnsMethodCalculate.markStartTimeMs("isDownloadingUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        zContains = this.f307611a.contains(str);
        SnsMethodCalculate.markEndTimeMs("isDownloadingUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        return zContains;
    }

    public final void m(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("preDownloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        if (TextUtils.isEmpty(str)) {
            m2.s("AdLandingPageResPreloader", "predownload img url==null, compType=" + str2, null);
            SnsMethodCalculate.markEndTimeMs("preDownloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            return;
        }
        if (!k(str)) {
            this.f307611a.add(str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 33);
            t0.b("adId", str, true, 0, 0, new n0(this, str2, str));
            SnsMethodCalculate.markEndTimeMs("preDownloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
            return;
        }
        m2.s("AdLandingPageResPreloader", "predownload img busy, compType=" + str2 + ", url=" + str, null);
        SnsMethodCalculate.markEndTimeMs("preDownloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }

    public void o(String str, String str2, sq3.b bVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("startPreDownloadResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        m2.j("AdLandingPageResPreloader", "adVideoPreload, landingpage, startPreDownloadResource, preloadScene=" + i16 + ", preloadConfig=" + bVar, null);
        this.f307614d = i16;
        this.f307613c = bVar;
        if ((i16 == 4 || i16 == 5) && bv3.o0.a(str, str2)) {
            long jE1 = x8.E1(bv3.o0.c(str, gl.m.COL_ADXML, ".adxml.canvasShareInfo.canvasId"));
            String strC = bv3.o0.c(str, str2, ".adxml.canvasShareInfo.uxInfo");
            String strC2 = bv3.o0.c(str, str2, ".adxml.canvasShareInfo.canvasDynamicInfo");
            int i17 = i16 == 4 ? 3 : 5;
            a aVar = new a();
            aVar.f307504d = false;
            s1.e(jE1, 0, 0, i17, strC, strC2, aVar, new i0(this, jE1, str2, i16), null);
        } else {
            e(str, str2, i16);
        }
        SnsMethodCalculate.markStartTimeMs("preloadWuid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        if (i16 == 2 || i16 == 4 || i16 == 5 || i16 == 6) {
            SnsMethodCalculate.markStartTimeMs("preloadWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
            m2.j("AdWuidHelper", "preloadWuid, scene=" + i16, null);
            qu3.x0.b(true);
            SnsMethodCalculate.markEndTimeMs("preloadWuid", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWuidHelper");
        }
        SnsMethodCalculate.markEndTimeMs("preloadWuid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        SnsMethodCalculate.markEndTimeMs("startPreDownloadResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
    }
}
