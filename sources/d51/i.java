package d51;

import ah0.v;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1505;
    public static final String NAME = "showSmileyPanel";

    /* renamed from: g, reason: collision with root package name */
    public final d f208193g = new d();

    /* renamed from: h, reason: collision with root package name */
    public int f208194h;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null || t8Var.getContext() == null || jSONObject == null) {
            return;
        }
        v.V(new h(this, t8Var, jSONObject, i16));
    }
}
