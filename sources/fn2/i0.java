package fn2;

import android.os.Build;
import dh.t0;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import yg.b3;

/* loaded from: classes11.dex */
public final class i0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f232115a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f232116b;

    public i0(m0 m0Var, JSONObject jSONObject) {
        this.f232115a = m0Var;
        this.f232116b = jSONObject;
    }

    @Override // dh.t0
    public void accept(Object obj) throws JSONException {
        b3 b3Var = (b3) obj;
        double d16 = b3Var.f436306h;
        m0 m0Var = this.f232115a;
        float fE = m0.e(m0Var, d16);
        float fE2 = m0.e(m0Var, b3Var.f436304f);
        float fE3 = m0.e(m0Var, b3Var.f436305g);
        boolean z16 = true;
        List listI = ph5.c0.i(Float.valueOf(fE), Float.valueOf(fE2), Float.valueOf(fE3));
        if (listI.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                if (Build.VERSION.SDK_INT < 29 || ((Number) it.next()).floatValue() <= 0.0f) {
                    break;
                }
            }
            z16 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        if (!boolValueOf.booleanValue()) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            return;
        }
        JSONObject jSONObject = this.f232116b;
        jSONObject.put("thermalStatusNon", 0);
        jSONObject.put("thermalStatusAvg", Float.valueOf(fE));
        jSONObject.put("thermalStatusMax", Float.valueOf(fE2));
        jSONObject.put("thermalStatusMin", Float.valueOf(fE3));
    }
}
