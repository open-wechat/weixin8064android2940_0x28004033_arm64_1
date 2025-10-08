package tk4;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class o implements d4 {

    /* renamed from: d */
    public final /* synthetic */ q f365264d;

    public o(q qVar) {
        this.f365264d = qVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() throws JSONException {
        q qVar = this.f365264d;
        z0 z0Var = qVar.f365274c;
        if (z0Var == null) {
            return true;
        }
        m71.e eVar = z0Var.f365315n;
        int currentPosition = eVar != null ? eVar.getCurrentPosition() : 0;
        double d16 = 1000;
        int i16 = (int) (qVar.f365275d * d16);
        try {
            if (Math.abs(currentPosition - qVar.f365276e) < 250) {
                return true;
            }
            qVar.f365276e = currentPosition;
            double d17 = (i16 * 1.0d) / d16;
            double dDoubleValue = new BigDecimal((currentPosition * 1.0d) / d16).setScale(3, 4).doubleValue();
            JSONObject jSONObjectC = qVar.c();
            jSONObjectC.put("position", dDoubleValue);
            jSONObjectC.put("duration", d17);
            qVar.a("onVideoTimeUpdate", jSONObjectC);
            return true;
        } catch (JSONException e16) {
            m2.e(qVar.f365272a, "OnXWebVideoTimeUpdate fail", e16);
            return true;
        }
    }
}
