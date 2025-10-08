package iv2;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.u0;
import vt2.w0;
import vt2.x0;

/* loaded from: classes9.dex */
public final class n0 implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f272666a;

    public n0(String str) {
        this.f272666a = str;
    }

    @Override // vt2.w0
    public void a(u0 u0Var) throws JSONException {
        if (u0Var == null) {
            return;
        }
        m2.j("showInputToolView", "GameInputStateChange onChanged state = " + u0Var, null);
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).qc()) {
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gamecenter_identifier", this.f272666a);
            jSONObject.put("isShow", u0Var.f386121d);
            jSONObject.put("inputHeight", u0Var.f386120c);
            jSONObject.put("inputTop", u0Var.f386119b);
            jSONObject.put("contentText", u0Var.f386118a);
            ((com.tencent.mm.feature.lite.i) g0Var).getClass();
            com.tencent.mm.plugin.lite.w.l("GCInputStateChange", jSONObject);
        }
    }

    @Override // vt2.w0
    public void b(JSONObject jSONObject) {
        x0.f386125a.f386126a.remove(this.f272666a);
        if (jSONObject != null) {
            m2.j("showInputToolView", "onFinish result = " + jSONObject, null);
            if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).qc()) {
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                com.tencent.mm.plugin.lite.w.l("GCInputDidCommit", jSONObject);
            }
        }
    }
}
