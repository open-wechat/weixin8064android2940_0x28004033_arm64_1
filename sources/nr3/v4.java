package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class v4 implements di5.p {
    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$1");
        String str = (String) obj;
        FinderObject finderObject = (FinderObject) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        SnsMethodCalculate.markStartTimeMs("preloadFinderFeedsResources", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", "reqFinderFeedsObjectIds, encryptedObjectId is null", null);
            SnsMethodCalculate.markEndTimeMs("preloadFinderFeedsResources", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        } else if (finderObject == null) {
            c5.f313582a.remove(str);
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", "reqFinderFeedsObjectIds, finderObject is null", null);
            SnsMethodCalculate.markEndTimeMs("preloadFinderFeedsResources", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        } else if (c5.f313584c == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", "finderPreloadVideoService is null", null);
            SnsMethodCalculate.markEndTimeMs("preloadFinderFeedsResources", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        } else {
            long id6 = finderObject.getId();
            c5.f313583b.put(str, Long.valueOf(id6));
            ((rd5.t0) rd5.t0.f344539d).g(new w4(str, id6, finderObject));
            SnsMethodCalculate.markEndTimeMs("preloadFinderFeedsResources", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$1");
        return f0Var;
    }
}
