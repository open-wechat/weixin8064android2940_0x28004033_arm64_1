package ki4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(JSONObject jSONObject, m mVar) {
        boolean z16 = true;
        if (mVar == null) {
            return true;
        }
        long jOptLong = jSONObject.optLong(AppMeasurement.Param.TIMESTAMP);
        long j16 = jOptLong ^ Long.MIN_VALUE;
        int iCompare = Long.compare(j16, Long.MIN_VALUE);
        long j17 = mVar.f290433a;
        if (iCompare > 0) {
            long j18 = j17 ^ Long.MIN_VALUE;
            if (Long.compare(j18, Long.MIN_VALUE) > 0 && Long.compare(j16, j18) < 0) {
                z16 = false;
            }
        }
        if (!z16) {
            m2.s("FTSGlobalTeachHistory", "filter history " + jSONObject + " for timestamp " + ((Object) oh5.x.a(jOptLong)) + " and minTimestamp " + ((Object) oh5.x.a(j17)), null);
        }
        return z16;
    }
}
