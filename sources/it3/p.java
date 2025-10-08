package it3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wk5.n0;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a */
    public static final Map f272407a = new LinkedHashMap();

    /* renamed from: b */
    public static final Map f272408b = new LinkedHashMap();

    /* renamed from: c */
    public static final oh5.g f272409c = oh5.h.a(o.f272406d);

    public static final List a(Activity activity, String mbCompId) {
        lt3.a aVarA;
        Collection collectionValues;
        SnsMethodCalculate.markStartTimeMs("getJsCompInfoInAdLandingMbComp", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        List listQ0 = null;
        if (activity == null) {
            m2.s("SnsAdMB", "getJsCompInfoInAdLandingMbComp: the activity is null", null);
            SnsMethodCalculate.markEndTimeMs("getJsCompInfoInAdLandingMbComp", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
            return null;
        }
        if (mbCompId == null || n0.K(mbCompId)) {
            m2.s("SnsAdMB", "getJsCompInfoInAdLandingMbComp: the magic component id is empty", null);
            SnsMethodCalculate.markEndTimeMs("getJsCompInfoInAdLandingMbComp", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
            return null;
        }
        e eVar = (e) ((LinkedHashMap) f272407a).get(Integer.valueOf(activity.hashCode()));
        if (eVar == null || (aVarA = eVar.a()) == null) {
            m2.e("SnsAdMB", "the ad landing page helper is null, can't obtain the js component inf ", null);
            SnsMethodCalculate.markEndTimeMs("getJsCompInfoInAdLandingMbComp", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getJsComponentInformation", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        kotlin.jvm.internal.o.g(mbCompId, "mbCompId");
        Map map = (Map) ((LinkedHashMap) aVarA.f300432c).get(mbCompId);
        if (map == null || (collectionValues = map.values()) == null) {
            m2.s("LandingPageMagic", "there is no js component in magic brush component: [" + mbCompId + ']', null);
        } else {
            listQ0 = ph5.n0.Q0(collectionValues);
        }
        SnsMethodCalculate.markEndTimeMs("getJsComponentInformation", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        SnsMethodCalculate.markEndTimeMs("getJsCompInfoInAdLandingMbComp", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        return listQ0;
    }
}
