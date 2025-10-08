package nr3;

import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class m4 {
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.database.Cursor a(android.database.Cursor r16, ht4.i0 r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.m4.a(android.database.Cursor, ht4.i0, java.lang.String):android.database.Cursor");
    }

    public static List b(List list) {
        SnsMethodCalculate.markStartTimeMs("getDelAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        k4 k4Var = null;
        for (int i16 = 0; i16 < list.size(); i16++) {
            k4 k4Var2 = (k4) list.get(i16);
            AdSnsInfo adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(k4Var2.f313729b);
            long j16 = k4Var2.f313729b;
            String strT0 = pw3.x0.t0(j16);
            if (adSnsInfoX0 != null) {
                k4Var2.f313730c = adSnsInfoX0.field_createAdTime;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdHelper", "getDelAdByTime, no ad, snsId=" + strT0, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdHelper", "getDelAdByTime, snsId=" + strT0 + ", idx=" + k4Var2.f313728a + ", time=" + k4Var2.f313730c, null);
            if (k4Var == null || k4Var2.f313728a - k4Var.f313728a != 1) {
                k4Var = k4Var2;
            } else if (k4Var2.f313730c > k4Var.f313730c) {
                arrayList.add(new l4(0L, k4Var.f313729b));
                k4Var = k4Var2;
            } else {
                arrayList.add(new l4(0L, j16));
                k4Var.f313728a = k4Var2.f313728a;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdHelper", "getDelAdByTime, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", adCount=" + list.size() + ", delCount=" + arrayList.size(), null);
        SnsMethodCalculate.markEndTimeMs("getDelAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper");
        return arrayList;
    }
}
