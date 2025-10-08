package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class y4 implements di5.p {
    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$4");
        String str = (String) obj;
        FinderObject finderObject = (FinderObject) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$4");
        boolean zK0 = x8.K0(str);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", "onAddAppear req finderFeedsObjectIds, encryptedObjectId is null", null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$4");
        } else if (finderObject == null) {
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            c5.f313582a.remove(str);
            com.tencent.mm.sdk.platformtools.m2.e("FinderAdPreloadHelper", "onAddAppear req finderFeedsObjectIds, finderObject is null", null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$4");
        } else {
            long id6 = finderObject.getId();
            c5.f313583b.put(str, Long.valueOf(id6));
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "onAddAppear req finderFeedsObjectIds received, encryptedObjectId is " + str + ", objectId is " + id6, null);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$4");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$4");
        return f0Var;
    }
}
