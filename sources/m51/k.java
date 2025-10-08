package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.k0;

/* loaded from: classes8.dex */
public final class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 119;
    private static final String NAME = "removeTextArea";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        p5 p5Var = (p5) lVar;
        try {
            k0.b(new j(this, new WeakReference(p5Var), jSONObject.getInt("inputId"), i16));
        } catch (JSONException unused) {
            p5Var.a(i16, o("fail:invalid data"));
        }
    }
}
