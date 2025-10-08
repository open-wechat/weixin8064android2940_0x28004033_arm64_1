package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class y extends x {
    private static final int CTRL_INDEX = 111;
    private static final String NAME = "updateTextArea";

    @Override // m51.x, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        super.A((p5) lVar, jSONObject, i16);
    }

    @Override // m51.a
    public boolean G(ge1.g gVar, JSONObject jSONObject, p5 p5Var, int i16) {
        ge1.i iVar = (ge1.i) gVar;
        boolean zG = super.G(iVar, jSONObject, p5Var, i16);
        iVar.f237720u = Boolean.TRUE;
        Object objOpt = jSONObject.opt("confirm");
        iVar.f237721v = objOpt == null ? null : ue.f.c(objOpt);
        if (jSONObject.has("adjustKeyboardTo")) {
            iVar.C = jSONObject.optString("adjustKeyboardTo", "cursor");
        }
        return zG;
    }

    @Override // m51.x
    /* renamed from: H */
    public void A(p5 p5Var, JSONObject jSONObject, int i16) throws JSONException {
        super.A(p5Var, jSONObject, i16);
    }
}
