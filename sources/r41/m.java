package r41;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m extends c41.h {
    public static final int CTRL_INDEX = 69;
    public static final String NAME = "drawCanvas";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("canvasId");
    }

    @Override // c41.h
    public boolean L(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject, c41.n nVar) {
        if (!(view instanceof CoverViewContainer)) {
            m2.j("MicroMsg.JsApiDrawCanvas", "drawCanvas failed, view is not a instance of CoverViewContainer.(%s)", Integer.valueOf(i16));
            return false;
        }
        KeyEvent.Callback callback = (View) ((CoverViewContainer) view).d(View.class);
        if (!(callback instanceof e21.b)) {
            m2.j("MicroMsg.JsApiDrawCanvas", "drawCanvas failed, view is not a instance of AppBrandDrawableView.(%s)", Integer.valueOf(i16));
            return false;
        }
        System.currentTimeMillis();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
        e21.b bVar = (e21.b) callback;
        if (jSONObject.optBoolean("reserve")) {
            bVar.a(jSONArrayOptJSONArray, new k(this, nVar));
        } else {
            bVar.e(jSONArrayOptJSONArray, new l(this, nVar));
        }
        bVar.b();
        System.currentTimeMillis();
        return true;
    }
}
