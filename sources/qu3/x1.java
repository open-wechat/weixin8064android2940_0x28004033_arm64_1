package qu3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.q84;
import wq4.x4;

/* loaded from: classes4.dex */
public abstract class x1 {

    /* renamed from: a */
    public static final Set f340397a = Collections.synchronizedSet(new HashSet());

    /* renamed from: b */
    public static final Set f340398b = Collections.synchronizedSet(new HashSet());

    public static /* synthetic */ Set a() {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        return f340397a;
    }

    public static boolean b() {
        SnsMethodCalculate.markStartTimeMs("checkNetStatus", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        boolean z16 = w4.y(a3.f181960a) || w4.q(a3.f181960a) || w4.r(a3.f181960a);
        SnsMethodCalculate.markEndTimeMs("checkNetStatus", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        return z16;
    }

    public static void c(LinkedList linkedList, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkPreloadAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (linkedList == null || linkedList.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("checkPreloadAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return;
        }
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            e((x4) linkedList.get(i17), i16);
        }
        SnsMethodCalculate.markEndTimeMs("checkPreloadAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
    }

    public static boolean d(TimeLineObject timeLineObject, ADXml aDXml, ADInfo aDInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkPreloadAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        try {
            System.currentTimeMillis();
            y1.b(i16);
            k();
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "checkPreloadAdResource, exp=" + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, checkPreloadAdResourceByTLObj", th6);
        }
        if (!b()) {
            m2.s("TimeLineAdPreloadHelper", "checkPreloadAdResource, network is not wifi or 4G,5G", null);
            SnsMethodCalculate.markEndTimeMs("checkPreloadAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return false;
        }
        f(timeLineObject, aDXml, aDInfo, i16);
        System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("checkPreloadAdResource", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0092 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0096 A[Catch: all -> 0x010e, TryCatch #0 {all -> 0x010e, blocks: (B:48:0x0011, B:52:0x0045, B:54:0x004c, B:56:0x005d, B:66:0x00ca, B:68:0x00ce, B:70:0x00d2, B:72:0x00d8, B:74:0x00e4, B:75:0x00e6, B:77:0x00ef, B:78:0x00f8, B:80:0x00fe, B:83:0x0107, B:62:0x0096, B:64:0x00b4, B:65:0x00bb, B:57:0x0079), top: B:89:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4 A[Catch: all -> 0x010e, TryCatch #0 {all -> 0x010e, blocks: (B:48:0x0011, B:52:0x0045, B:54:0x004c, B:56:0x005d, B:66:0x00ca, B:68:0x00ce, B:70:0x00d2, B:72:0x00d8, B:74:0x00e4, B:75:0x00e6, B:77:0x00ef, B:78:0x00f8, B:80:0x00fe, B:83:0x0107, B:62:0x0096, B:64:0x00b4, B:65:0x00bb, B:57:0x0079), top: B:89:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef A[Catch: all -> 0x010e, TryCatch #0 {all -> 0x010e, blocks: (B:48:0x0011, B:52:0x0045, B:54:0x004c, B:56:0x005d, B:66:0x00ca, B:68:0x00ce, B:70:0x00d2, B:72:0x00d8, B:74:0x00e4, B:75:0x00e6, B:77:0x00ef, B:78:0x00f8, B:80:0x00fe, B:83:0x0107, B:62:0x0096, B:64:0x00b4, B:65:0x00bb, B:57:0x0079), top: B:89:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe A[Catch: all -> 0x010e, TRY_LEAVE, TryCatch #0 {all -> 0x010e, blocks: (B:48:0x0011, B:52:0x0045, B:54:0x004c, B:56:0x005d, B:66:0x00ca, B:68:0x00ce, B:70:0x00d2, B:72:0x00d8, B:74:0x00e4, B:75:0x00e6, B:77:0x00ef, B:78:0x00f8, B:80:0x00fe, B:83:0x0107, B:62:0x0096, B:64:0x00b4, B:65:0x00bb, B:57:0x0079), top: B:89:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0107 A[Catch: all -> 0x010e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x010e, blocks: (B:48:0x0011, B:52:0x0045, B:54:0x004c, B:56:0x005d, B:66:0x00ca, B:68:0x00ce, B:70:0x00d2, B:72:0x00d8, B:74:0x00e4, B:75:0x00e6, B:77:0x00ef, B:78:0x00f8, B:80:0x00fe, B:83:0x0107, B:62:0x0096, B:64:0x00b4, B:65:0x00bb, B:57:0x0079), top: B:89:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(wq4.x4 r14, int r15) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu3.x1.e(wq4.x4, int):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(39:223|225|(3:(1:231)(1:232)|(1:234)(1:235)|236)(1:228)|229|237|(1:239)(1:240)|241|(1:244)|245|(7:247|(1:249)(1:250)|251|(1:253)(1:254)|255|(1:257)(1:258)|(1:260)(1:261))(1:262)|263|430|264|265|429|(2:267|268)(24:269|428|(3:300|301|302)(2:274|(2:276|277)(2:278|(2:280|281)(2:282|(2:284|285)(3:287|(21:(2:296|297)(2:290|(3:292|296|297)(4:293|294|295|297))|311|(1:313)(2:314|(2:316|(2:318|(1:322)(1:321))(0))(0))|323|(1:352)(1:(1:351)(2:334|(1:350)(4:338|(3:340|(1:435)(2:347|433)|348)|432|349)))|353|(3:355|(4:358|(2:360|439)(2:361|(2:363|(2:365|441)(1:440))(2:366|(2:368|442)(2:369|(2:371|(2:373|444)(1:443))(2:374|438))))|375|356)|437)|376|(5:382|(2:385|383)|445|386|(1:392))|393|(2:395|(1:397)(2:398|(1:400)(2:401|(1:403)(1:404))))|405|426|406|(1:410)|414|(1:420)|421|(1:423)|424|425)(1:298)|299))))|303|311|(0)(0)|323|(2:325|352)(0)|353|(0)|376|(7:378|380|382|(1:383)|445|386|(3:388|390|392))|393|(0)|405|426|406|(2:408|410)|414|(3:416|418|420)|421|(0)|424|425)|286|303|311|(0)(0)|323|(0)(0)|353|(0)|376|(0)|393|(0)|405|426|406|(0)|414|(0)|421|(0)|424|425|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0525, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0526, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("TimeLineAdPreloadHelper", r0.toString(), null);
        pw3.p.c("TimeLineAdPreloadHelper, preloadFinderFeeds", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:313:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0480 A[LOOP:2: B:383:0x047a->B:385:0x0480, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0505 A[Catch: all -> 0x0525, TryCatch #0 {all -> 0x0525, blocks: (B:406:0x0501, B:408:0x0505, B:410:0x0509), top: B:426:0x0501 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x057e  */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(com.tencent.mm.protocal.protobuf.TimeLineObject r19, com.tencent.mm.plugin.sns.storage.ADXml r20, com.tencent.mm.plugin.sns.storage.ADInfo r21, int r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu3.x1.f(com.tencent.mm.protocal.protobuf.TimeLineObject, com.tencent.mm.plugin.sns.storage.ADXml, com.tencent.mm.plugin.sns.storage.ADInfo, int):void");
    }

    public static void g(String str, String str2, String str3, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return;
        }
        String strE = z16 ? bv3.m.e(str) : mx3.t0.l("adId", str);
        if (!TextUtils.isEmpty(strE) && w6.k(strE)) {
            m2.j("TimeLineAdPreloadHelper", str3 + " file exists, snsId=" + str2 + ", useCdn=" + z16 + ", filePath=" + strE, null);
            SnsMethodCalculate.markEndTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return;
        }
        if (z16) {
            Set set = f340398b;
            if (set.contains(str)) {
                m2.s("TimeLineAdPreloadHelper", str3 + " [cdn] downloading, snsId=" + str2, null);
                SnsMethodCalculate.markEndTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
                return;
            }
            set.add(str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 34);
            bv3.m.d(str, new u1(str3, str2, str));
        } else {
            Set set2 = f340397a;
            if (set2.contains(str)) {
                m2.s("TimeLineAdPreloadHelper", str3 + " [http] downloading, snsId=" + str2, null);
                SnsMethodCalculate.markEndTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
                return;
            }
            set2.add(str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 34);
            mx3.t0.a(str, true, 41, 0, new v1(str3, str2, str));
        }
        SnsMethodCalculate.markEndTimeMs("downloadImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
    }

    public static void h(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("downloadImageByCdn", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        g(str, str2, str3, true);
        SnsMethodCalculate.markEndTimeMs("downloadImageByCdn", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
    }

    public static void i(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("downloadImageByHttp", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        g(str, str2, str3, false);
        SnsMethodCalculate.markEndTimeMs("downloadImageByHttp", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
    }

    public static void j(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("downloadImageByLandingPage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("downloadImageByLandingPage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return;
        }
        String strL = mx3.t0.l("adId", str);
        if (!TextUtils.isEmpty(strL) && w6.k(strL)) {
            m2.j("TimeLineAdPreloadHelper", str2 + " [landingPageImg] file exists, filePath=" + strL, null);
            SnsMethodCalculate.markEndTimeMs("downloadImageByLandingPage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return;
        }
        Set set = f340397a;
        if (!set.contains(str)) {
            set.add(str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 34);
            mx3.t0.d("adId", str, new t1(str, str2));
            SnsMethodCalculate.markEndTimeMs("downloadImageByLandingPage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return;
        }
        m2.s("TimeLineAdPreloadHelper", str2 + ", [landingPageImg] downloading", null);
        SnsMethodCalculate.markEndTimeMs("downloadImageByLandingPage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
    }

    public static void k() {
        String strB;
        SnsMethodCalculate.markStartTimeMs("preloadAdDeviceInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (xq3.b.class) {
            SnsMethodCalculate.markStartTimeMs("preloadDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
            xq3.a aVar = new xq3.a();
            xq3.a.a(aVar, true, true);
            strB = xq3.a.b(aVar);
            boolean z16 = x8.f182599a;
            if (strB == null) {
                strB = "";
            }
            SnsMethodCalculate.markEndTimeMs("preloadDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        }
        m2.j("TimeLineAdPreloadHelper", "AdDeviceInfo.preloadDeviceInfo, timeCost = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", ret = " + strB, null);
        SnsMethodCalculate.markEndTimeMs("preloadAdDeviceInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(mt3.q r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu3.x1.l(mt3.q, boolean):void");
    }

    public static boolean m(mt3.q qVar, String str, boolean z16) {
        ADXml aDXml;
        q84 q84VarB;
        SnsMethodCalculate.markStartTimeMs("preloadLookbookCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (qVar == null || (aDXml = qVar.f306790b) == null || !aDXml.isLookbookCardAd() || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("preloadLookbookCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return false;
        }
        m2.j("TimeLineAdPreloadHelper", "preloadLookbookCardRes, snsId=" + str, null);
        try {
            List<wu3.q> listC = aDXml.adLookbookInfo.c();
            if (bv3.b0.b(listC)) {
                SnsMethodCalculate.markEndTimeMs("preloadLookbookCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
                return true;
            }
            for (wu3.q qVar2 : listC) {
                if (qVar2 != null && (q84VarB = qVar2.b()) != null) {
                    if (qVar2.c()) {
                        nr3.e0.c(qVar, q84VarB, str);
                        q(q84VarB, str);
                    } else {
                        String str2 = q84VarB.f408104i;
                        if (!TextUtils.isEmpty(str2)) {
                            bv3.m.d(str2, new s1(str2));
                        }
                    }
                }
            }
            q84 q84VarF = aDXml.adLookbookInfo.f();
            if (q84VarF != null) {
                nr3.e0.c(qVar, q84VarF, str);
                q(q84VarF, str);
            }
            SnsMethodCalculate.markEndTimeMs("preloadLookbookCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return true;
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "preloadLookbookCardRes exp = " + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, preload lookbook cardRes exp", th6);
            SnsMethodCalculate.markEndTimeMs("preloadLookbookCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return true;
        }
    }

    public static void n(String str) {
        SnsMethodCalculate.markStartTimeMs("preloadPag", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        try {
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "onPreloadPagFile, exp=" + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, onPreloadPagFile", th6);
        }
        if (w6.k(mx3.t0.m("adId", str))) {
            SnsMethodCalculate.markEndTimeMs("preloadPag", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        } else {
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.a(str);
            SnsMethodCalculate.markEndTimeMs("preloadPag", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        }
    }

    public static boolean o(mt3.q qVar, String str, boolean z16) {
        ADXml aDXml;
        SnsMethodCalculate.markStartTimeMs("preloadSlideFullCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (qVar == null || (aDXml = qVar.f306790b) == null || aDXml.adSliderFullCardInfo == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("preloadSlideFullCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return false;
        }
        try {
            List<uq3.u0> list = aDXml.adSliderFullCardInfo.resInfoList;
            if (bv3.b0.b(list)) {
                SnsMethodCalculate.markEndTimeMs("preloadSlideFullCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
                return false;
            }
            for (uq3.u0 u0Var : list) {
                if (u0Var != null) {
                    if (u0Var.a()) {
                        nr3.e0.c(qVar, u0Var.f375038e, str);
                        if (l0.d()) {
                            s(u0Var.f375038e, str, z16);
                        }
                        q(u0Var.f375038e, str);
                    } else {
                        mx3.t0.d("adId", u0Var.f375038e.f408104i, new b2(null));
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("preloadSlideFullCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return true;
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "preloadSlideFullCardRes exp = " + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, preloadSlideFullCardRes", th6);
            SnsMethodCalculate.markEndTimeMs("preloadSlideFullCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return false;
        }
    }

    public static boolean p(mt3.q qVar, String str, boolean z16) {
        ADXml aDXml;
        SnsMethodCalculate.markStartTimeMs("preloadTopicCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (qVar == null || (aDXml = qVar.f306790b) == null || aDXml.adFinderTopicInfo == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("preloadTopicCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return false;
        }
        try {
            List list = aDXml.adFinderTopicInfo.f374913f;
            if (bv3.b0.b(list)) {
                SnsMethodCalculate.markEndTimeMs("preloadTopicCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
                return false;
            }
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                uq3.h0 h0Var = (uq3.h0) it.next();
                if (h0Var != null && h0Var.a()) {
                    s(h0Var.f374931i, str, z16);
                    q(h0Var.f374931i, str);
                }
            }
            SnsMethodCalculate.markEndTimeMs("preloadTopicCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return true;
        } catch (Throwable th6) {
            m2.e("TimeLineAdPreloadHelper", "preloadTopicCardRes exp=" + th6.toString(), null);
            pw3.p.c("TimeLineAdPreloadHelper, preloadTopicCardRes", th6);
            SnsMethodCalculate.markEndTimeMs("preloadTopicCardRes", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return false;
        }
    }

    public static boolean q(q84 q84Var, String str) {
        SnsMethodCalculate.markStartTimeMs("startPreloadThumb", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (!w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var))) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 34);
            x3.h(new r1(str, q84Var));
            SnsMethodCalculate.markEndTimeMs("startPreloadThumb", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return true;
        }
        m2.s("TimeLineAdPreloadHelper", "startPreloadThumb, file Exists, snsId=" + str + ", mediaId=" + q84Var.f408099d, null);
        SnsMethodCalculate.markEndTimeMs("startPreloadThumb", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        return false;
    }

    public static boolean r(q84 q84Var, String str, boolean z16) {
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("startPreloadThumb", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (!z16) {
            boolean zQ = q(q84Var, str);
            SnsMethodCalculate.markEndTimeMs("startPreloadThumb", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return zQ;
        }
        SnsMethodCalculate.markStartTimeMs("startPreloadBigImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.L(q84Var))) {
            m2.s("TimeLineAdPreloadHelper", "startPreloadBigImage, file Exists, snsId=" + str + ", mediaId=" + q84Var.f408099d, null);
            SnsMethodCalculate.markEndTimeMs("startPreloadBigImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            z17 = false;
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 34);
            x3.h(new w1(str, q84Var));
            SnsMethodCalculate.markEndTimeMs("startPreloadBigImage", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            z17 = true;
        }
        SnsMethodCalculate.markEndTimeMs("startPreloadThumb", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        return z17;
    }

    public static boolean s(q84 q84Var, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("startPreloadVideo", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        if (z16) {
            m2.s("TimeLineAdPreloadHelper", "adVideoPreload, timeline offlineVideo, forbidden, snsId=" + str + ", mediaId=" + q84Var.f408099d, null);
            SnsMethodCalculate.markEndTimeMs("startPreloadVideo", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return false;
        }
        String str2 = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.T(q84Var);
        if (!w6.k(str2)) {
            x3.h(new q1(str, q84Var));
            SnsMethodCalculate.markEndTimeMs("startPreloadVideo", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
            return true;
        }
        m2.s("TimeLineAdPreloadHelper", "adVideoPreload, timeline offlineVideo, file Exists, snsId=" + str + ", mediaId=" + q84Var.f408099d + ", filePath=" + str2, null);
        SnsMethodCalculate.markEndTimeMs("startPreloadVideo", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimeLineAdPreloadHelper");
        return false;
    }
}
