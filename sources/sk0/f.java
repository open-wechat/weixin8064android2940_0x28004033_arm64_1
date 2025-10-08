package sk0;

import ah0.v;
import bk0.i;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nk0.s;
import nk0.x;
import nk0.z;
import oh5.f0;
import ok0.r;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends i {
    @Override // l23.c0
    public String f() {
        return "updateFrameSet";
    }

    @Override // bk0.i
    public void y(Object view, JSONObject data) {
        f0 f0Var;
        di5.a aVar;
        o.g(view, "view");
        o.g(data, "data");
        super.y(view, data);
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("position");
        JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("status");
        if (jSONObjectOptJSONObject2 != null) {
            int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("width") : 0;
            int iOptInt2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height") : 0;
            String strOptString = jSONObjectOptJSONObject2.optString("frameSetId");
            boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isOutOfBounds");
            m2.j("MicroMsg.MBJsApiUpdateFrameSet.SCL", "setFrameSetStatus " + strOptString + ' ' + zOptBoolean + ' ' + iOptInt + ' ' + iOptInt2, null);
            r rVar = (r) n0.c(r.class);
            o.d(strOptString);
            x xVarDa = ((z) rVar).da(strOptString);
            if (xVarDa != null) {
                if (jSONObjectOptJSONObject2.has("isOutOfBounds")) {
                    boolean z16 = !zOptBoolean;
                    xVarDa.f312503j = z16;
                    v.V(new s(xVarDa, z16));
                }
                xVarDa.j(iOptInt, iOptInt2);
                if (iOptInt2 > 0 && (aVar = xVarDa.f312501h) != null) {
                    aVar.invoke();
                    xVarDa.f312501h = null;
                }
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.s("MicroMsg.MBJsApiUpdateFrameSet.SCL", "frameSet not found!", null);
            }
        }
    }
}
