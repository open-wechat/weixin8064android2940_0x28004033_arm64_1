package uq3;

import android.util.SparseArray;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes4.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public SparseArray f374989a;

    public static m a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo");
        try {
            m mVarB = b(map, str);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo");
            return mVarB;
        } catch (Throwable unused) {
            m2.e("AdDynamicUpdateInfo", "parse the update info failed!!", null);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo");
            return null;
        }
    }

    public static m b(Map map, String str) {
        l lVarA;
        SnsMethodCalculate.markStartTimeMs("parseInternal", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo");
        m mVar = null;
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parseInternal", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo");
            return null;
        }
        SparseArray sparseArray = null;
        for (int i16 = 0; i16 < 20; i16++) {
            if (i16 == 0) {
                lVarA = l.a(map, str + ".action");
                if (lVarA != null) {
                    sparseArray = new SparseArray();
                }
            } else {
                lVarA = l.a(map, str + ".action" + i16);
            }
            if (lVarA == null || sparseArray == null) {
                break;
            }
            sparseArray.put(lVarA.f374975a, lVarA);
        }
        if (sparseArray != null && sparseArray.size() > 0) {
            mVar = new m();
            mVar.f374989a = sparseArray;
        }
        SnsMethodCalculate.markEndTimeMs("parseInternal", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo");
        return mVar;
    }
}
