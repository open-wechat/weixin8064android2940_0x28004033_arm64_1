package gd;

import com.tencent.mm.plugin.appbrand.jsapi.file.v;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h extends z0 {
    public static final int CTRL_INDEX = 401;
    public static final String NAME = "canvasToTempFilePathSync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) {
        p5 p5VarL0 = ((t8) lVar).l0();
        if (((jd.g) p5VarL0.P0(jd.g.class)) == null) {
            return o("fail");
        }
        v vVarD = g.D(p5VarL0, jSONObject, true);
        return r(vVarD.f76511b, vVarD.f76510a);
    }
}
