package g51;

import com.tencent.mm.plugin.appbrand.jsruntime.v;
import com.tencent.mm.plugin.appbrand.t8;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 861;
    public static final String NAME = "faceDetect";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        f fVarB = f.b();
        fVarB.f236132b.execute(new g(this, fVarB, (t8) lVar, i16, jSONObject));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public ByteBuffer y(String str, v vVar, int i16) {
        return "frameBuffer".equalsIgnoreCase(str) ? vVar.t0(i16, true) : vVar.t0(i16, false);
    }
}
