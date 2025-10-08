package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.p0;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class i extends v {
    public static final int CTRL_INDEX = 110;
    public static final String NAME = "insertTextArea";

    @Override // m51.v, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A((p5) lVar, jSONObject, i16);
    }

    @Override // m51.v
    public void H(p0 p0Var) {
        p0Var.f86332e = new f(this, p0Var);
    }

    @Override // m51.v
    public p0 I(WeakReference weakReference, String str, int i16) {
        return new g(this, weakReference, i16, str);
    }

    @Override // m51.v
    /* renamed from: K */
    public void A(p5 p5Var, JSONObject jSONObject, int i16) {
        super.A(p5Var, jSONObject, i16);
    }

    @Override // m51.v
    public boolean L(ge1.f fVar, JSONObject jSONObject, p5 p5Var, int i16) {
        if (!super.L(fVar, jSONObject, p5Var, i16)) {
            return false;
        }
        fVar.f237720u = Boolean.TRUE;
        fVar.R = "textarea";
        fVar.S = false;
        fVar.T = false;
        fVar.f237721v = Boolean.valueOf(jSONObject.optBoolean("confirm", true));
        fVar.G = Boolean.valueOf(jSONObject.optBoolean("showCoverView", false));
        fVar.C = jSONObject.optString("adjustKeyboardTo", "cursor");
        return true;
    }
}
