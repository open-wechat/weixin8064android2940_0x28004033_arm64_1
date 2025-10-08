package qs3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import mx3.s1;
import ph5.p0;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f339586a = new s();

    public static final void a(s sVar, long j16, String str, String str2, boolean z16, di5.p pVar) {
        SnsMethodCalculate.markStartTimeMs("access$preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        sVar.getClass();
        SnsMethodCalculate.markStartTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        String strF = j.f();
        mx3.a aVar = new mx3.a();
        aVar.f307504d = false;
        aVar.f307505e = strF;
        j jVar = j.f339563a;
        if (!j.h(jVar.c(j.e(jVar, j16, str, str2, null, 8, null)))) {
            if (pVar != null) {
                pVar.invoke(0, Boolean.TRUE);
            }
            s1.e(j16, 1, z16 ? 1 : 0, 0, str2, str, aVar, new r(pVar), null);
        }
        SnsMethodCalculate.markEndTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        SnsMethodCalculate.markEndTimeMs("access$preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
    }

    public static final void c(ADInfo aDInfo, AdClickActionInfo adClickActionInfo, boolean z16) {
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        SnsMethodCalculate.markStartTimeMs("supportVangoghPreloadRes", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
        if (v.a()) {
            try {
                int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ad_vangogh_page_res_preload, 1);
                m2.j("SnsAd.DynamicCanvas", "Vangogh Res Preload: the switch value is " + iSa, null);
                z17 = iSa > 0;
                SnsMethodCalculate.markEndTimeMs("supportVangoghPreloadRes", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            } catch (Throwable unused) {
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("supportVangoghPreloadRes", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            z17 = false;
        }
        if (!z17) {
            m2.j("SnsAd.VangoghResPreloader", "the vangogh preload is disable", null);
            SnsMethodCalculate.markEndTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
            return;
        }
        if (aDInfo == null) {
            m2.s("SnsAd.VangoghResPreloader", "the ad info is null, is it ad?", null);
            SnsMethodCalculate.markEndTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
            return;
        }
        if (adClickActionInfo == null) {
            m2.s("SnsAd.VangoghResPreloader", "the click action info is null!!?", null);
            SnsMethodCalculate.markEndTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
            return;
        }
        String str = adClickActionInfo.f152854r0;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j16 = adClickActionInfo.f152852q0;
        if (adClickActionInfo.f152821b == 23) {
            if (!(str2.length() == 0) && j16 > 0) {
                m2.j("SnsAd.VangoghResPreloader", "it is going to preload vangogh page data, dynamicCanvasInfo is ".concat(str2), null);
                ah0.v.v(new q(j16, str2, aDInfo, z16));
                SnsMethodCalculate.markEndTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
                return;
            }
        }
        m2.s("SnsAd.VangoghResPreloader", "the click action info has no vangogh parameter!!", null);
        SnsMethodCalculate.markEndTimeMs("preloadVangogh", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
    }

    public final List b(String str) {
        SnsMethodCalculate.markStartTimeMs("parseJson", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        lf0.e eVarF = new lf0.g(str).f("preload");
        if (eVarF == null || eVarF.length() == 0) {
            p0 p0Var = p0.f327427d;
            SnsMethodCalculate.markEndTimeMs("parseJson", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
            return p0Var;
        }
        ArrayList arrayList = new ArrayList();
        int length = eVarF.length();
        for (int i16 = 0; i16 < length; i16++) {
            lf0.g gVarK = eVarF.k(i16);
            String strOptString = gVarK.optString("url");
            String str2 = strOptString == null ? "" : strOptString;
            long jOptLong = gVarK.optLong("size");
            int iOptInt = gVarK.optInt("type");
            String strOptString2 = gVarK.optString("md5");
            String str3 = strOptString2 == null ? "" : strOptString2;
            if ((str2.length() > 0) && iOptInt == 1) {
                arrayList.add(new n(str2, iOptInt, str3, jOptLong));
            }
        }
        SnsMethodCalculate.markEndTimeMs("parseJson", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader");
        return arrayList;
    }
}
