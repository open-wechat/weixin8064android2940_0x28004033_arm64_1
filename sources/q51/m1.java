package q51;

import org.json.JSONObject;

/* loaded from: classes11.dex */
public class m1 extends b {
    public static final int CTRL_INDEX = 200;
    public static final String NAME = "moveMapMarkerAlong";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        zc1.k0.a().postToWorker(new j1(this, lVar, jSONObject, i16));
    }

    public final void F(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, boolean z16) {
        C(lVar, i16, o(str), str.equals("ok"), z16);
    }
}
