package qt3;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import mt3.q;
import nr3.e0;
import oh5.n;
import pw3.p;
import qu3.x1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f340142a = oh5.h.a(j.f340141d);

    /* renamed from: b, reason: collision with root package name */
    public i f340143b;

    public final void a(List list) {
        q qVar;
        q84 q84Var;
        String str;
        String str2;
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("dispatchPreload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("dispatchPreload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rt3.f fVar = (rt3.f) it.next();
            Objects.toString(fVar);
            fVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getResourceType", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
            SnsMethodCalculate.markEndTimeMs("getResourceType", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
            int i16 = fVar.f349555a;
            String str5 = "";
            if (i16 == 2) {
                boolean z16 = true;
                g0.INSTANCE.y(1911, 5);
                SnsMethodCalculate.markStartTimeMs("doPreloadImage", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                rt3.g gVar = fVar instanceof rt3.g ? (rt3.g) fVar : null;
                if (gVar != null) {
                    SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.preload.detector.UrlPreloadItem");
                    str3 = gVar.f349559e;
                    SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.preload.detector.UrlPreloadItem");
                } else {
                    str3 = null;
                }
                if (str3 != null && str3.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    m2.s("TimelineAdPullPreloader", "doPreloadImage, imageUrl=null", null);
                    SnsMethodCalculate.markEndTimeMs("doPreloadImage", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                } else {
                    i iVar = this.f340143b;
                    if (iVar != null && (str4 = iVar.f340140c) != null) {
                        str5 = str4;
                    }
                    if (fVar.b(2)) {
                        x1.i(str3, str5, fVar.a());
                    } else if (fVar.b(4)) {
                        x1.j(str3, fVar.a());
                    } else {
                        x1.h(str3, str5, fVar.a());
                    }
                    SnsMethodCalculate.markEndTimeMs("doPreloadImage", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                }
            } else if (i16 == 3) {
                boolean z17 = true;
                g0.INSTANCE.y(1911, 6);
                SnsMethodCalculate.markStartTimeMs("doPreloadPag", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                rt3.g gVar2 = fVar instanceof rt3.g ? (rt3.g) fVar : null;
                if (gVar2 != null) {
                    SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.preload.detector.UrlPreloadItem");
                    str2 = gVar2.f349559e;
                    SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.ad.preload.detector.UrlPreloadItem");
                } else {
                    str2 = null;
                }
                if (str2 != null && str2.length() != 0) {
                    z17 = false;
                }
                if (z17) {
                    m2.s("TimelineAdPullPreloader", "doPreloadPag, pagUrl=null", null);
                    SnsMethodCalculate.markEndTimeMs("doPreloadPag", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                } else {
                    x1.n(str2);
                    SnsMethodCalculate.markEndTimeMs("doPreloadPag", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                }
            } else if (i16 == 4) {
                g0.INSTANCE.y(1911, 7);
                SnsMethodCalculate.markStartTimeMs("doPreloadMedia", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                rt3.e eVar = fVar instanceof rt3.e ? (rt3.e) fVar : null;
                if (eVar != null) {
                    SnsMethodCalculate.markStartTimeMs("getMedia", "com.tencent.mm.plugin.sns.ad.preload.detector.MediaPreloadItem");
                    q84Var = eVar.f349554e;
                    SnsMethodCalculate.markEndTimeMs("getMedia", "com.tencent.mm.plugin.sns.ad.preload.detector.MediaPreloadItem");
                } else {
                    q84Var = null;
                }
                if (q84Var == null) {
                    m2.s("TimelineAdPullPreloader", "doPreloadVideoThumb, media=null", null);
                    SnsMethodCalculate.markEndTimeMs("doPreloadMedia", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                } else {
                    i iVar2 = this.f340143b;
                    if (iVar2 != null && (str = iVar2.f340140c) != null) {
                        str5 = str;
                    }
                    SnsMethodCalculate.markStartTimeMs("isVideoMedia", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                    int i17 = q84Var.f408100e;
                    boolean z18 = i17 == 6 || i17 == 4;
                    SnsMethodCalculate.markEndTimeMs("isVideoMedia", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                    if (z18) {
                        if (fVar.b(1)) {
                            i iVar3 = this.f340143b;
                            e0.c(iVar3 != null ? iVar3.f340138a : null, q84Var, str5);
                            x1.q(q84Var, str5);
                        }
                        i iVar4 = this.f340143b;
                        boolean z19 = iVar4 != null ? iVar4.f340139b : true;
                        if (fVar.b(8)) {
                            x1.s(q84Var, str5, z19);
                        } else {
                            fVar.b(16);
                        }
                    } else {
                        if (fVar.b(2)) {
                            x1.h(q84Var.f408104i, str5, fVar.a());
                        }
                        if (fVar.b(4)) {
                            x1.j(q84Var.f408104i, fVar.a());
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("doPreloadMedia", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                }
            } else if (i16 == 5) {
                g0.INSTANCE.y(1911, 8);
                i iVar5 = this.f340143b;
                ADInfo aDInfo = (iVar5 == null || (qVar = iVar5.f340138a) == null) ? null : qVar.f306789a;
                SnsMethodCalculate.markStartTimeMs("doPreloadClickInfo", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
                rt3.c cVar = fVar instanceof rt3.c ? (rt3.c) fVar : null;
                AdClickActionInfo adClickActionInfoC = cVar != null ? cVar.c() : null;
                if (adClickActionInfoC != null) {
                    adClickActionInfoC.g(aDInfo);
                }
                SnsMethodCalculate.markEndTimeMs("doPreloadClickInfo", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
            }
        }
        SnsMethodCalculate.markEndTimeMs("dispatchPreload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
    }

    public final void b(Object obj) {
        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
        if (obj == null) {
            SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SnsMethodCalculate.markStartTimeMs("getMDetector", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
        rt3.a aVar = (rt3.a) ((n) this.f340142a).getValue();
        SnsMethodCalculate.markEndTimeMs("getMDetector", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
        List listB = aVar.b(obj);
        StringBuilder sb6 = new StringBuilder("preload, totalNum=");
        sb6.append(listB != null ? Integer.valueOf(((ArrayList) listB).size()) : null);
        sb6.append(", detectCost=");
        sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb6.append(", snsId=");
        i iVar = this.f340143b;
        sb6.append(iVar != null ? iVar.f340140c : null);
        m2.j("TimelineAdPullPreloader", sb6.toString(), null);
        if (!(listB == null || listB.isEmpty())) {
            try {
                a(listB);
            } catch (Throwable th6) {
                p.c("TimelineAdPreloader dispatchPreload", th6);
            }
            m2.j("TimelineAdPullPreloader", "preload, totalCost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
            return;
        }
        m2.j("TimelineAdPullPreloader", "preload, empty, target=" + obj, null);
        if (obj instanceof ADXml) {
            g0.INSTANCE.y(1911, 3);
        } else if (obj instanceof ADInfo) {
            g0.INSTANCE.y(1911, 4);
        }
        SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.TimelineAdPullPreloader");
    }
}
