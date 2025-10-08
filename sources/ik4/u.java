package ik4;

import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f270683d;

    public u(String str) {
        this.f270683d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        String str = this.f270683d;
        m2.j("MicroMsg.WebSearch.SosUtil", "setPreGetParams: %s", str);
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th6) {
                m2.e("MicroMsg.WebSearch.SosUtil", "setPreGetParams err", th6);
            }
        } else {
            jSONObject = null;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("extReqParams") : "";
        com.tencent.mm.plugin.websearch.t0 t0Var = (com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class));
        if (t0Var.f171615q == null) {
            t0Var.f171615q = r4.I("WebSearchLogic", 2, null);
        }
        r4 r4Var = t0Var.f171615q;
        r4Var.A("websearch_preget_extReqParams", strOptString);
        r4Var.x("websearch_preget_version", o1.a(0));
    }
}
