package bu0;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.wc3;

/* loaded from: classes7.dex */
public class b implements g2 {

    /* renamed from: a */
    public final /* synthetic */ String f17795a;

    public b(d dVar, String str) {
        this.f17795a = str;
    }

    @Override // bu0.g2
    public void a(int i16, int i17, String str, f2 f2Var) throws JSONException {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "onSceneEnd errType = " + i16 + ", errCode = " + i17 + ",errMsg = " + str, null);
        if (i16 != 0 || i17 != 0) {
            f2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizAttrRenovator", "scene.getType() = %s", 1769);
            return;
        }
        wc3 wc3Var = ((r2) f2Var).f17930f;
        if (wc3Var == null) {
            wc3Var = new wc3();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "resp : %s", wc3Var.f413286d);
        vj.o oVarG1 = x2.Ka().g1(this.f17795a);
        try {
            jSONObject = x8.K0(oVarG1.field_extInfo) ? new JSONObject() : new JSONObject(oVarG1.field_extInfo);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizAttrRenovator", "create Json object from extInfo error. %s.", e16);
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("MMBizMenu", wc3Var.f413286d);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizAttrRenovator", "updateExtInfoAttrs MMBizMenu failed\uff1avalue(%s), exception : %s.", wc3Var.f413286d, e17);
        }
        if (!x8.K0(wc3Var.f413286d)) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WX_PAY_REVEIVE_PLUGIN_MENU_STRING_SYNC, wc3Var.f413286d);
        }
        oVarG1.field_extInfo = jSONObject.toString();
        x2.Ka().replace(oVarG1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "Update bizInfo attributes successfully.", null);
    }
}
