package tq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import pw3.x0;

/* loaded from: classes4.dex */
public final class a {
    public a(i iVar) {
    }

    public final b a(JSONObject json) {
        SnsMethodCalculate.markStartTimeMs("parseFromStorageJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord$Companion");
        o.g(json, "json");
        long jOptLong = json.optLong("snsId");
        String strOptString = json.optString("aboveSnsId", "");
        String strOptString2 = json.optString("belowSnsId", "");
        long jOptLong2 = json.optLong("createTime");
        if (jOptLong == 0) {
            SnsMethodCalculate.markEndTimeMs("parseFromStorageJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord$Companion");
            return null;
        }
        if (strOptString == null || strOptString.length() == 0) {
            if (strOptString2 == null || strOptString2.length() == 0) {
                SnsMethodCalculate.markEndTimeMs("parseFromStorageJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord$Companion");
                return null;
            }
        }
        String strT0 = x0.t0(jOptLong);
        o.d(strT0);
        o.d(strOptString);
        o.d(strOptString2);
        b bVar = new b(jOptLong, strT0, jOptLong2, 0, 0, 0, null, strOptString, strOptString2, false, 632, null);
        SnsMethodCalculate.markEndTimeMs("parseFromStorageJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord$Companion");
        return bVar;
    }
}
