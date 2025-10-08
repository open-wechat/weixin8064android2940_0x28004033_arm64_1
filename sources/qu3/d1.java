package qu3;

import android.widget.TextView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public abstract class d1 {

    /* renamed from: a */
    public static final Map f340285a = new ConcurrentHashMap();

    public static boolean a(ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("checkAdExtTailWording", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
        boolean z16 = false;
        if (aDInfo == null) {
            SnsMethodCalculate.markEndTimeMs("checkAdExtTailWording", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return false;
        }
        boolean z17 = !x8.K0(aDInfo.adExtTailWording) && aDInfo.adExtTailWordingExchangeValue > 0;
        if (z17) {
            boolean zContains = aDInfo.adExtTailWording.contains("%d");
            int iIndexOf = aDInfo.adExtTailWording.indexOf("%");
            int iLastIndexOf = aDInfo.adExtTailWording.lastIndexOf("%");
            if (zContains && iIndexOf == iLastIndexOf) {
                z16 = true;
            }
            z17 = z16;
        }
        SnsMethodCalculate.markEndTimeMs("checkAdExtTailWording", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
        return z17;
    }

    public static boolean b(ADInfo aDInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("checkOriginAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
        if (aDInfo == null || ((aDInfo.adActionExtTailType != ADInfo.ADChainStrengthenUserInfoFormatWording || x8.K0(aDInfo.adActionExtTailWording) || aDInfo.adActionExtUserList.size() <= 0) && (aDInfo.adActionExtTailType != ADInfo.ADChainStrengthenDefaultWording || x8.K0(aDInfo.adActionExtTailWording)))) {
            SnsMethodCalculate.markEndTimeMs("checkOriginAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return false;
        }
        m2.j("DynamicDataReqHelper", "use init adChainData", null);
        ((ConcurrentHashMap) f340285a).put(str, Long.valueOf(System.currentTimeMillis()));
        SnsMethodCalculate.markEndTimeMs("checkOriginAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
        return true;
    }

    public static void c(int i16, String str, ADInfo aDInfo, SnsObject snsObject, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("updateAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
        if (aDInfo == null || x8.K0(str)) {
            m2.e("DynamicDataReqHelper", "adInfo or snsId is null, snsId = " + str, null);
            SnsMethodCalculate.markEndTimeMs("updateAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return;
        }
        if (snsObject == null) {
            m2.e("DynamicDataReqHelper", "snsObject is null, snsId = " + str, null);
            SnsMethodCalculate.markEndTimeMs("updateAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return;
        }
        if (aDInfo.adChainType != 1) {
            m2.j("DynamicDataReqHelper", "adChainType is not 1, snsId = " + str, null);
            SnsMethodCalculate.markEndTimeMs("updateAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return;
        }
        if (snsInfo != null && snsInfo.getAdXml().isHideAdChainStrengthenLabel()) {
            m2.j("DynamicDataReqHelper", "isHideAdChainStrengthenLabel is 1, snsId = " + str, null);
            SnsMethodCalculate.markEndTimeMs("updateAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return;
        }
        int i17 = aDInfo.adChainTypeExpireTime;
        int i18 = i17 == 0 ? CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL : i17 * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = f340285a;
        Long l16 = (Long) ((ConcurrentHashMap) map).get(str);
        if (jCurrentTimeMillis - (l16 == null ? 0L : l16.longValue()) < i18) {
            SnsMethodCalculate.markEndTimeMs("updateAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return;
        }
        HashSet hashSetC = pw3.l0.C(snsObject);
        HashSet hashSetA = pw3.l0.A(snsObject);
        mt3.n0 n0Var = new mt3.n0(i16, "", aDInfo.aid, str, aDInfo.uxInfo, pw3.l0.B(hashSetC, hashSetA).size(), hashSetC.size(), hashSetA.size());
        rg0.j1.d().a(4342, new c1(i16, str, null));
        rg0.j1.n().f345592b.g(n0Var);
        ((ConcurrentHashMap) map).put(str, Long.valueOf(jCurrentTimeMillis));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 43);
        SnsMethodCalculate.markEndTimeMs("updateAdChainData", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
    }

    public static void d(TextView textView, SnsObject snsObject, ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("updateAdExtTailWording", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
        if (textView == null || snsObject == null || aDInfo == null) {
            SnsMethodCalculate.markEndTimeMs("updateAdExtTailWording", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
            return;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("getLikeCommentUsersUnion", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            HashSet hashSetB = pw3.l0.B(pw3.l0.C(snsObject), pw3.l0.A(snsObject));
            if (!x8.K0(snsObject.Username)) {
                hashSetB.remove(snsObject.Username);
            }
            SnsMethodCalculate.markEndTimeMs("getLikeCommentUsersUnion", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
            textView.setText(String.format(aDInfo.adExtTailWording, Integer.valueOf(Math.max(hashSetB.size(), aDInfo.adExtTailWordingExchangeValue))));
            textView.setVisibility(0);
            if (aDInfo.adExtTailWordingExchangeValue < hashSetB.size()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 51);
            }
        } catch (Throwable th6) {
            textView.setVisibility(8);
            m2.e("DynamicDataReqHelper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateAdExtTailWording", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper");
    }
}
