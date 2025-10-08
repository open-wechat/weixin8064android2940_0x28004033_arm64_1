package i51;

import android.content.Context;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import j20.u;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import qw2.q0;
import qw2.r1;
import qw2.v0;
import rd5.t0;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1077;
    public static final String NAME = "shareInvitationToLiveRoom";

    /* renamed from: g, reason: collision with root package name */
    public static volatile boolean f267027g = true;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        c0 c0Var = (c0) lVar;
        m2.j("JsApiShareInvitationToLiveRoom", "invoke jsapi", null);
        if (!f267027g) {
            m2.j("JsApiShareInvitationToLiveRoom", "enableInvoke is false", null);
            String str = TextUtils.isEmpty(null) ? "cancel" : null;
            if (str == null) {
                str = "";
            }
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
            return;
        }
        f267027g = false;
        ((t0) t0.f344539d).j(new l$$a(), 300L);
        r1 r1Var = (r1) n0.c(r1.class);
        Context context = c0Var.getContext();
        String appId = c0Var.getAppId();
        int i17 = c0Var.I0().a0().f72851g;
        l$$b l__b = new l$$b(this, c0Var, i16);
        v0 v0Var = (v0) r1Var;
        v0Var.getClass();
        o.g(context, "context");
        o.g(appId, "appId");
        if (((u) n0.c(u.class)).fa(appId, i17).booleanValue()) {
            ((t0) t0.f344539d).B(new q0(v0Var, context, jSONObject, appId, i17, l__b));
        } else {
            m2.e("MicroMsg.GameLiveAppbrandProcessService", "startPlayGameAnchorSetting failed, not gameliving", null);
        }
    }
}
