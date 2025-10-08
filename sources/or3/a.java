package or3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.b1;
import com.tencent.mm.plugin.sns.storage.i0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigAvif;
import com.tencent.mm.repairer.config.ad.RepairerConfigAvifAdLandingPage;
import com.tencent.mm.repairer.config.ad.RepairerConfigEnableAvifFallback;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import oy1.e;
import pw3.l0;
import uq3.u0;
import uq3.x0;
import v55.c1;
import wk5.n0;
import wq4.q84;
import wu3.m;
import wu3.q;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f321507a = new a();

    /* renamed from: b */
    public static final Set f321508b = Collections.synchronizedSet(new HashSet());

    public static /* synthetic */ String b(a aVar, String str, boolean z16, boolean z17, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("appendAvifFlag$default", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        String strA = aVar.a(str, z16, z17);
        SnsMethodCalculate.markEndTimeMs("appendAvifFlag$default", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return strA;
    }

    public static final void c(String str, Bitmap bitmap, BitmapFactory.Options options) {
        SnsMethodCalculate.markStartTimeMs("checkAvifDecodeFailed", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        if (!n()) {
            SnsMethodCalculate.markEndTimeMs("checkAvifDecodeFailed", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        StringBuilder sb6 = new StringBuilder("checkAvifDecodeFailed, imageUrl is ");
        sb6.append(str);
        sb6.append(", options is ");
        sb6.append(options);
        sb6.append(", bitmap is null? == ");
        sb6.append(bitmap == null);
        m2.j("AdAvifHelper", sb6.toString(), null);
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("checkAvifDecodeFailed", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        if (!n0.A(str, "svp_use_avif_flag=1", false, 2, null)) {
            SnsMethodCalculate.markEndTimeMs("checkAvifDecodeFailed", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        Set set = f321508b;
        if (set.contains(str)) {
            m2.j("AdAvifHelper", "checkAvifDecodeFailed and decodeAvifFailedSet contains this imageUrl", null);
            SnsMethodCalculate.markEndTimeMs("checkAvifDecodeFailed", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        if (options != null) {
            String str2 = options.outMimeType;
            if (!(str2 == null || str2.length() == 0)) {
                String str3 = options.outMimeType;
                if (!(str3 != null && str3.equals("image/avif"))) {
                    m2.s("AdAvifHelper", "checkAvifDecodeFailed, non-avif image but there is avif flag in image url", null);
                } else if (bitmap == null) {
                    set.add(str);
                    d.a(str);
                    m2.e("AdAvifHelper", "checkAvifDecodeFailed, avif bitmap decode not success", null);
                } else {
                    m2.j("AdAvifHelper", "checkAvifDecodeFailed, avif bitmap decode success", null);
                }
                SnsMethodCalculate.markEndTimeMs("checkAvifDecodeFailed", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                return;
            }
        }
        m2.j("AdAvifHelper", "checkAvifDecodeFailed, which scene options is null?", null);
        SnsMethodCalculate.markEndTimeMs("checkAvifDecodeFailed", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
    }

    public static final String d(String str) {
        SnsMethodCalculate.markStartTimeMs("checkDownloadNewImgNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        if (!n()) {
            SnsMethodCalculate.markEndTimeMs("checkDownloadNewImgNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        m2.j("AdAvifHelper", "checkDownloadNewImgNeedFallbackAvif, imageUrl is " + str, null);
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("checkDownloadNewImgNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        if (!n0.A(str, "svp_use_avif_flag=1", false, 2, null)) {
            SnsMethodCalculate.markEndTimeMs("checkDownloadNewImgNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        if (!f321508b.contains(str)) {
            m2.j("AdAvifHelper", "checkDownloadNewImgNeedFallbackAvif, decodeAvifFailedSet not contains this imageUrl", null);
            SnsMethodCalculate.markEndTimeMs("checkDownloadNewImgNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        g0.INSTANCE.z(2001L, 17L);
        String strH = f321507a.h(str);
        SnsMethodCalculate.markEndTimeMs("checkDownloadNewImgNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return strH;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0062 A[Catch: all -> 0x009e, LOOP:0: B:52:0x005c->B:54:0x0062, LOOP_END, TryCatch #0 {all -> 0x009e, blocks: (B:35:0x0015, B:37:0x0021, B:39:0x0025, B:41:0x0038, B:43:0x003e, B:47:0x0050, B:49:0x0054, B:51:0x0058, B:52:0x005c, B:54:0x0062, B:55:0x0071, B:56:0x0074), top: B:62:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(com.tencent.mm.plugin.sns.storage.AdSnsInfo r12, java.lang.String r13) {
        /*
            java.lang.String r0 = "AdAvifHelper"
            java.lang.String r1 = "checkModifyAdSnsInfoForAvif"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.lang.String r3 = "adSnsInfo"
            kotlin.jvm.internal.o.g(r12, r3)
            java.lang.String r3 = "logTag"
            kotlin.jvm.internal.o.g(r13, r3)
            r3 = 0
            long r4 = r12.field_snsId     // Catch: java.lang.Throwable -> L9e
            java.lang.String r4 = pw3.x0.t0(r4)     // Catch: java.lang.Throwable -> L9e
            boolean r5 = m()     // Catch: java.lang.Throwable -> L9e
            if (r5 != 0) goto L25
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)     // Catch: java.lang.Throwable -> L9e
            return
        L25:
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9e
            com.tencent.mm.protocal.protobuf.TimeLineObject r7 = r12.getTimeLine()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r8 = "getTimeLine(...)"
            kotlin.jvm.internal.o.f(r7, r8)     // Catch: java.lang.Throwable -> L9e
            boolean r8 = o()     // Catch: java.lang.Throwable -> L9e
            if (r8 == 0) goto L4f
            boolean r8 = k()     // Catch: java.lang.Throwable -> L9e
            if (r8 != 0) goto L4f
            com.tencent.mm.plugin.sns.storage.ADXml r8 = r12.getAdXml()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r9 = "getAdXml(...)"
            kotlin.jvm.internal.o.f(r8, r9)     // Catch: java.lang.Throwable -> L9e
            boolean r8 = i(r8)     // Catch: java.lang.Throwable -> L9e
            if (r8 == 0) goto L4f
            r8 = 1
            goto L50
        L4f:
            r8 = 0
        L50:
            wq4.r50 r9 = r7.ContentObj     // Catch: java.lang.Throwable -> L9e
            if (r9 == 0) goto L74
            java.util.LinkedList r9 = r9.f408750h     // Catch: java.lang.Throwable -> L9e
            if (r9 == 0) goto L74
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L9e
        L5c:
            boolean r10 = r9.hasNext()     // Catch: java.lang.Throwable -> L9e
            if (r10 == 0) goto L71
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> L9e
            wq4.q84 r10 = (wq4.q84) r10     // Catch: java.lang.Throwable -> L9e
            or3.a r11 = or3.a.f321507a     // Catch: java.lang.Throwable -> L9e
            kotlin.jvm.internal.o.d(r10)     // Catch: java.lang.Throwable -> L9e
            r11.q(r10, r8)     // Catch: java.lang.Throwable -> L9e
            goto L5c
        L71:
            r12.setTimeLine(r7)     // Catch: java.lang.Throwable -> L9e
        L74:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            r12.<init>()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r7 = "checkModifyAdSnsInfoForAvif, snsId="
            r12.append(r7)     // Catch: java.lang.Throwable -> L9e
            r12.append(r4)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r4 = ", logTag=\""
            r12.append(r4)     // Catch: java.lang.Throwable -> L9e
            r12.append(r13)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r13 = "\", cost="
            r12.append(r13)     // Catch: java.lang.Throwable -> L9e
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9e
            long r7 = r7 - r5
            r12.append(r7)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L9e
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r3)     // Catch: java.lang.Throwable -> L9e
            goto Lb0
        L9e:
            r12 = move-exception
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r4 = "checkModifyAdSnsInfoForAvif, exp="
            r13.<init>(r4)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r3)
        Lb0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: or3.a.e(com.tencent.mm.plugin.sns.storage.AdSnsInfo, java.lang.String):void");
    }

    public static final ADXml f(ADXml aDXml, String snsId) {
        q84 q84VarB;
        List<u0> list;
        List listC;
        SnsMethodCalculate.markStartTimeMs("checkModifyAdXmlForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        o.g(snsId, "snsId");
        try {
        } catch (Throwable th6) {
            m2.e("AdAvifHelper", "checkModifyAdXmlForAvif, exp=" + th6, null);
        }
        if (m() && aDXml != null) {
            System.currentTimeMillis();
            boolean z16 = o() && !k() && i(aDXml);
            i0 i0Var = aDXml.adCombinedGridInfo;
            a aVar = f321507a;
            if (i0Var != null && (listC = i0Var.c()) != null) {
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    q84 q84VarB2 = ((b1) it.next()).b();
                    if (q84VarB2 != null) {
                        aVar.q(q84VarB2, z16);
                    }
                }
            }
            x0 x0Var = aDXml.adSliderFullCardInfo;
            if (x0Var != null && (list = x0Var.resInfoList) != null) {
                Iterator<u0> it5 = list.iterator();
                while (it5.hasNext()) {
                    q84 q84Var = it5.next().f375038e;
                    if (q84Var != null) {
                        aVar.q(q84Var, z16);
                    }
                }
            }
            m mVar = aDXml.adLookbookInfo;
            if (mVar != null) {
                for (q qVar : mVar.c()) {
                    if (qVar != null && (q84VarB = qVar.b()) != null) {
                        aVar.q(q84VarB, z16);
                    }
                }
            }
            System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("checkModifyAdXmlForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return aDXml;
        }
        SnsMethodCalculate.markEndTimeMs("checkModifyAdXmlForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return aDXml;
    }

    public static final void g(q84 media) {
        SnsMethodCalculate.markStartTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        o.g(media, "media");
        if (!n()) {
            SnsMethodCalculate.markEndTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        String str = media.f408104i;
        m2.j("AdAvifHelper", "checkSnsThumbNeedFallbackAvif, imageUrl is " + str, null);
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        o.d(str);
        if (!n0.y(str, "svp_use_avif_flag=1", false)) {
            SnsMethodCalculate.markEndTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        if (!f321508b.contains(str)) {
            m2.j("AdAvifHelper", "checkSnsThumbNeedFallbackAvif, decodeAvifFailedSet not contains this imageUrl", null);
            SnsMethodCalculate.markEndTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return;
        }
        g0.INSTANCE.z(2001L, 17L);
        SnsMethodCalculate.markStartTimeMs("fallbackMediaObjAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        m2.j("AdAvifHelper", "fallbackMediaObjAvif, media.type=" + media.f408100e + ", mediaType=" + media.S, null);
        int i16 = media.f408100e;
        a aVar = f321507a;
        if (i16 == 6 || i16 == 4) {
            media.f408104i = aVar.h(media.f408104i);
        } else {
            media.f408102g = aVar.h(media.f408102g);
            media.f408104i = aVar.h(media.f408104i);
        }
        SnsMethodCalculate.markEndTimeMs("fallbackMediaObjAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        SnsMethodCalculate.markEndTimeMs("checkSnsThumbNeedFallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
    }

    public static final boolean i(ADXml adXml) {
        SnsMethodCalculate.markStartTimeMs("isAdSupportAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        o.g(adXml, "adXml");
        boolean z16 = false;
        boolean z17 = adXml.imageUseAVIF;
        g0.INSTANCE.z(2001L, z17 ? 5L : 6L);
        if (l0.W()) {
            SnsMethodCalculate.markStartTimeMs("getRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            int iG = c1.f378898a.g(new RepairerConfigAvif());
            SnsMethodCalculate.markEndTimeMs("getRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            if (iG == 1) {
                z16 = true;
            } else if (iG != 2) {
                z16 = z17;
            }
            z17 = z16;
        }
        SnsMethodCalculate.markEndTimeMs("isAdSupportAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return z17;
    }

    public static final boolean k() {
        SnsMethodCalculate.markStartTimeMs("isExptDeviceDisable", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        try {
            boolean z16 = ((e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_ad_device_disable_avif, 0) > 0;
            if (z16) {
                g0.INSTANCE.z(2001L, 9L);
            }
            SnsMethodCalculate.markEndTimeMs("isExptDeviceDisable", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdAvifHelper", "isExptDeviceDisableAvif, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("isExptDeviceDisable", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return false;
        }
    }

    public static final boolean l() {
        SnsMethodCalculate.markStartTimeMs("isExptEnableAdLandingPageAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        try {
            boolean z16 = ((e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_ad_landing_page_enable_avif, 0) > 0;
            g0.INSTANCE.z(2001L, z16 ? 14L : 15L);
            if (l0.W()) {
                SnsMethodCalculate.markStartTimeMs("getAdLandingRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                int iG = c1.f378898a.g(new RepairerConfigAvifAdLandingPage());
                SnsMethodCalculate.markEndTimeMs("getAdLandingRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                z16 = iG != 1 ? iG != 2 ? z16 : false : true;
            }
            SnsMethodCalculate.markEndTimeMs("isExptEnableAdLandingPageAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdAvifHelper", "isExptEnableAdLandingPageAvif, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("isExptEnableAdLandingPageAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return false;
        }
    }

    public static final boolean m() {
        SnsMethodCalculate.markStartTimeMs("isExptEnableAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        try {
            boolean z16 = ((e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_ad_enable_avif, 0) > 0;
            g0.INSTANCE.z(2001L, z16 ? 7L : 8L);
            if (l0.W()) {
                SnsMethodCalculate.markStartTimeMs("getRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                int iG = c1.f378898a.g(new RepairerConfigAvif());
                SnsMethodCalculate.markEndTimeMs("getRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                z16 = iG != 1 ? iG != 2 ? z16 : false : true;
            }
            SnsMethodCalculate.markEndTimeMs("isExptEnableAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdAvifHelper", "isExptEnableAvif, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("isExptEnableAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return false;
        }
    }

    public static final boolean n() {
        SnsMethodCalculate.markStartTimeMs("isExptEnableAvifFallback", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        try {
            boolean z16 = ((e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_ad_enable_fallback_avif, 0) > 0;
            if (l0.W()) {
                SnsMethodCalculate.markStartTimeMs("getAdEnableAvifFallbackRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                int iG = c1.f378898a.g(new RepairerConfigEnableAvifFallback());
                SnsMethodCalculate.markEndTimeMs("getAdEnableAvifFallbackRepairerConfigInt", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                z16 = iG != 1 ? iG != 2 ? z16 : false : true;
            }
            SnsMethodCalculate.markEndTimeMs("isExptEnableAvifFallback", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdAvifHelper", "isExptEnableAvifFallback, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("isExptEnableAvifFallback", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return false;
        }
    }

    public static final boolean o() {
        SnsMethodCalculate.markStartTimeMs("isSysSupportAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        boolean z16 = Build.VERSION.SDK_INT >= 31;
        g0.INSTANCE.z(2001L, z16 ? 10L : 11L);
        SnsMethodCalculate.markEndTimeMs("isSysSupportAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return z16;
    }

    public static final String p(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("modifyImageUrlForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        boolean z17 = false;
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("modifyImageUrlForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        if (!l()) {
            SnsMethodCalculate.markEndTimeMs("modifyImageUrlForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        if (o() && !k() && z16) {
            z17 = true;
        }
        String strD = d(f321507a.a(str, z17, true));
        SnsMethodCalculate.markEndTimeMs("modifyImageUrlForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return strD;
    }

    public final String a(String str, boolean z16, boolean z17) {
        String strR;
        SnsMethodCalculate.markStartTimeMs("appendAvifFlag", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("appendAvifFlag", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        if (z17) {
            if (!l()) {
                SnsMethodCalculate.markEndTimeMs("appendAvifFlag", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
                return str;
            }
        } else if (!m()) {
            SnsMethodCalculate.markEndTimeMs("appendAvifFlag", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        if (n0.A(str, "svp_use_avif_flag", false, 2, null)) {
            strR = z16 ? wk5.i0.r(str, "svp_use_avif_flag=0", "svp_use_avif_flag=1", false) : wk5.i0.r(str, "svp_use_avif_flag=1", "svp_use_avif_flag=0", false);
        } else {
            strR = pw3.x0.d(str, "svp_use_avif_flag", z16 ? "1" : "0");
        }
        m2.j("AdAvifHelper", "appendAvifFlag, ret=" + strR, null);
        SnsMethodCalculate.markEndTimeMs("appendAvifFlag", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return strR;
    }

    public final String h(String str) {
        SnsMethodCalculate.markStartTimeMs("fallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("fallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return str;
        }
        String strD = !n0.A(str, "svp_use_avif_flag", false, 2, null) ? pw3.x0.d(str, "svp_use_avif_flag", "0") : wk5.i0.r(str, "svp_use_avif_flag=1", "svp_use_avif_flag=0", false);
        m2.j("AdAvifHelper", "fallback, ret=" + strD, null);
        SnsMethodCalculate.markEndTimeMs("fallbackAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return strD;
    }

    public final boolean j(String path) {
        SnsMethodCalculate.markStartTimeMs("isAvifImageFile", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        o.g(path, "path");
        boolean z16 = false;
        if (!o()) {
            SnsMethodCalculate.markEndTimeMs("isAvifImageFile", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.graphics.e.d(path, options);
        String str = options.outMimeType;
        if (str != null && str.equals("image/avif")) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isAvifImageFile", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        return z16;
    }

    public final void q(q84 q84Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("modifyMediaObjForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
        if (q84Var != null) {
            int i16 = q84Var.f408100e;
            a aVar = f321507a;
            if (i16 == 6 || i16 == 4) {
                q84Var.f408104i = b(aVar, q84Var.f408104i, z16, false, 4, null);
            } else {
                q84Var.f408102g = b(aVar, q84Var.f408102g, z16, false, 4, null);
                q84Var.f408104i = b(aVar, q84Var.f408104i, z16, false, 4, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("modifyMediaObjForAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifHelper");
    }
}
