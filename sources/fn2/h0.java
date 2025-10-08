package fn2;

import dh.t0;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import yg.b3;

/* loaded from: classes11.dex */
public final class h0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f232110a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f232111b;

    public h0(m0 m0Var, JSONObject jSONObject) {
        this.f232110a = m0Var;
        this.f232111b = jSONObject;
    }

    @Override // dh.t0
    public void accept(Object obj) throws JSONException {
        b3 b3Var = (b3) obj;
        double d16 = b3Var.f436306h;
        m0 m0Var = this.f232110a;
        float fE = m0.e(m0Var, d16);
        float fE2 = m0.e(m0Var, b3Var.f436304f);
        float fE3 = m0.e(m0Var, b3Var.f436305g);
        boolean z16 = false;
        List listI = ph5.c0.i(Float.valueOf(fE), Float.valueOf(fE2), Float.valueOf(fE3));
        if (!listI.isEmpty()) {
            Iterator it = listI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                float fFloatValue = ((Number) it.next()).floatValue();
                if (fFloatValue <= 0.0f || ((int) fFloatValue) == Integer.MAX_VALUE) {
                    z16 = true;
                    break;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        if (!boolValueOf.booleanValue()) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            return;
        }
        Float fValueOf = Float.valueOf(fE);
        JSONObject jSONObject = this.f232111b;
        jSONObject.put("batteryTempAvg", fValueOf);
        jSONObject.put("batteryTempMax", Float.valueOf(fE2));
        jSONObject.put("batteryTempMin", Float.valueOf(fE3));
    }
}
