package n51;

import cb1.e;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import java.util.Map;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class c extends f {
    private static final int CTRL_INDEX = 1351;
    private static final String NAME = "updateCapsuleIcon";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (jSONObject == null || c0Var == null) {
            return;
        }
        c0Var.l0().X1 = jSONObject.optString("sessionBuffer");
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("key_appid", c0Var.I0().f70470m);
        lVarArr[1] = new oh5.l("key_type", cb1.a.KOUBEI);
        lVarArr[2] = new oh5.l("key_img_url", jSONObject.optString("iconUrl"));
        lVarArr[3] = new oh5.l("key_img_url_dark", jSONObject.optString("darkModeIconUrl"));
        h7 h7VarG2 = c0Var.I0().g2();
        lVarArr[4] = new oh5.l("key_page_path", h7VarG2 != null ? h7VarG2.e1() : null);
        lVarArr[5] = new oh5.l("key_session_buffer", jSONObject.optString("sessionBuffer"));
        lVarArr[6] = new oh5.l("key_show_duration", 4000L);
        lVarArr[7] = new oh5.l("key_allow_animation", Boolean.TRUE);
        Map mapJ = c1.j(lVarArr);
        cb1.f fVarA = cb1.c.a(c0Var.I0());
        if (fVarA != null) {
            fVarA.h(mapJ, e.TAIL, "");
        }
    }
}
