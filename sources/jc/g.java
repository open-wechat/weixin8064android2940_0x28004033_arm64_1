package jc;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.lite.w;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class g implements com.tencent.mm.wallet_core.g {

    /* renamed from: a */
    public final /* synthetic */ a f279061a;

    /* renamed from: b */
    public final /* synthetic */ h f279062b;

    /* renamed from: c */
    public final /* synthetic */ int f279063c;

    /* renamed from: d */
    public final /* synthetic */ String f279064d;

    public g(a aVar, h hVar, int i16, String str) {
        this.f279061a = aVar;
        this.f279062b = hVar;
        this.f279063c = i16;
        this.f279064d = str;
    }

    @Override // com.tencent.mm.wallet_core.g
    public final Intent onProcessEnd(int i16, Bundle bundle) throws JSONException {
        h hVar = this.f279062b;
        a aVar = this.f279061a;
        if (bundle == null) {
            aVar.onCall(kc.d.f288290a.e(null, "feedback data is null, please retry"));
            hVar.f279067b = null;
            return null;
        }
        boolean z16 = false;
        int i17 = bundle.getInt("key_process_result_code", 0);
        int i18 = bundle.getInt("key_process_err_code", 0);
        if (i17 == -1 && i18 == 0) {
            z16 = true;
        }
        int i19 = this.f279063c;
        String str = z16 ? i19 == 1 ? "openFingerprintPaySuccess" : "openFaceIdPaySuccess" : i19 == 1 ? "openFingerprintPayFailed" : "openFaceIdPayFailed";
        g0 g0Var = (g0) n0.c(g0.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_name", str);
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        w.k(this.f279064d, "pay.notifyAll", jSONObject);
        aVar.onCall(kc.c.i(kc.d.f288290a, null, null, 3, null));
        hVar.f279067b = null;
        return null;
    }
}
