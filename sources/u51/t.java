package u51;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.tl5;

/* loaded from: classes6.dex */
public final class t implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f370043a;

    /* renamed from: b */
    public final /* synthetic */ int f370044b;

    /* renamed from: c */
    public final /* synthetic */ u f370045c;

    public t(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, u uVar) {
        this.f370043a = c0Var;
        this.f370044b = i16;
        this.f370045c = uVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) throws JSONException {
        String str2;
        String str3;
        af0.c.b("MicroMsg.JsApiNativeWXPayCgiTunnel", "onGYNetEnd errType :" + i16 + " errCode: " + i17 + " errMsg :" + str, new Object[0]);
        u uVar = this.f370045c;
        int i18 = this.f370044b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f370043a;
        if (i16 != 0 || i17 != 0 || oVar.f66621b.f66604a == null) {
            af0.c.a("MicroMsg.JsApiNativeWXPayCgiTunnel", "nativeWXPayCgiTunnel cgi failed", new Object[0]);
            uVar.getClass();
            str2 = TextUtils.isEmpty(null) ? "fail:server system error" : null;
            str3 = str2 != null ? str2 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1000);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i18, uVar.u(str3, jSONObject));
            return;
        }
        af0.c.b("MicroMsg.JsApiNativeWXPayCgiTunnel", "nativeWXPayCgiTunnel cgi success", new Object[0]);
        ob0.m mVar = (ob0.m) n0.c(ob0.m.class);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        ((nb0.m) mVar).getClass();
        String str5 = ((tl5) fVar).f410864d;
        if (!x8.K0(str5)) {
            HashMap map = new HashMap();
            kotlin.jvm.internal.o.d(str5);
            map.put("respbuf", str5);
            uVar.getClass();
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            c0Var.a(i18, uVar.t("ok", map));
            return;
        }
        uVar.getClass();
        str2 = TextUtils.isEmpty(null) ? "ok" : null;
        str3 = str2 != null ? str2 : "";
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        c0Var.a(i18, uVar.u(str3, jSONObject2));
    }
}
