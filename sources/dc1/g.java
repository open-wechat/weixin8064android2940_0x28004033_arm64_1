package dc1;

import android.graphics.SurfaceTexture;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.k0;

/* loaded from: classes6.dex */
public final class g implements ga1.e {
    @Override // ga1.e
    public ga1.g a(View view, int i16, String params, SurfaceTexture surfaceTexture, ga1.f invoker) throws JSONException {
        o.g(params, "params");
        o.g(invoker, "invoker");
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", "create params:".concat(params), null);
        JSONObject jSONObject = new JSONObject(params).getJSONObject("position");
        int i17 = jSONObject.getInt("height");
        int i18 = jSONObject.getInt("width");
        h0 h0Var = new h0();
        h0 h0Var2 = new h0();
        k0.b(new b(h0Var, surfaceTexture, i18, i17, h0Var2, view, params, invoker));
        return new f(h0Var, h0Var2);
    }
}
