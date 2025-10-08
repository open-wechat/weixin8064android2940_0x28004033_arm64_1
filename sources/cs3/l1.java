package cs3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class l1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws JSONException {
        boolean zIsBrandAdded;
        com.tencent.mm.storage.d3 d3VarN;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryContactState");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString(d4.COL_USERNAME);
        if (f()) {
            o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            zIsBrandAdded = false;
            if (o3VarFa != null && !x8.K0(strOptString) && (d3VarN = o3VarFa.n(strOptString, true)) != null && d3VarN.u2()) {
                zIsBrandAdded = true;
            }
        } else {
            zIsBrandAdded = AdLandingPagesProxy.getInstance().isBrandAdded(strOptString);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isContact", zIsBrandAdded);
        m(jSONObject);
        b(jSONObject);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Contact", "the contact state is " + zIsBrandAdded, null);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryContactState");
    }
}
