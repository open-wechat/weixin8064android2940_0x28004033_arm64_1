package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c extends c0 {
    public static final int CTRL_INDEX = 139;
    public static final String NAME = "disableScrollBounce";

    public c() {
        super(db1.h.class);
    }

    @Override // j61.c0
    public void C(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16, Object obj) {
        h21.f fVarW0;
        p5 p5Var = (p5) yVar;
        db1.h hVar = (db1.h) obj;
        if (!jSONObject.has("disable")) {
            p5Var.a(i16, o("ok"));
            return;
        }
        if (jSONObject.optBoolean("disable", false) || (fVarW0 = p5Var.W0()) == null) {
            hVar.c(false);
        } else {
            hVar.c(fVarW0.f258325j);
        }
        p5Var.a(i16, o("ok"));
    }
}
