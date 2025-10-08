package c61;

import com.tencent.mm.plugin.appbrand.jsapi.s1;
import com.tencent.mm.plugin.appbrand.utils.z4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import rd5.t0;

/* loaded from: classes8.dex */
public final class b0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 789;
    public static final String NAME = "startNFCDiscovery";

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f19771g = oh5.h.a(a0.f19769d);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (lVar == null) {
            return;
        }
        if (!b61.d.c()) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13001, "fail:system NFC switch not opened", c1.h(new oh5.l("errCode", 13001))));
            return;
        }
        s1 s1Var = (s1) uc.f.a(s1.class);
        if (s1Var != null && !((z4) s1Var).a()) {
            lVar.a(i16, com.tencent.mm.plugin.appbrand.jsapi.nfc.v.a(this, 13019, "fail:user is not authorized", c1.h(new oh5.l("errCode", 13019))));
            return;
        }
        d61.w wVarA = d61.w.f208347c.a(lVar);
        if (jSONObject != null) {
            try {
                jSONObject.getBoolean("requireForegroundDispatch");
                wVarA.f208351b.getClass();
            } catch (Exception unused) {
            }
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = jSONObject.getJSONArray("filters");
                kotlin.jvm.internal.o.d(jSONArray);
                ys4.c.d(jSONArray, new x(arrayList));
                if (arrayList.size() > 0) {
                    wVarA.c(arrayList);
                }
            } catch (Exception unused2) {
            }
        }
        z zVar = new z(lVar, i16, this, wVarA);
        ((t0) t0.f344539d).B(new d61.s(wVarA, zVar));
    }
}
