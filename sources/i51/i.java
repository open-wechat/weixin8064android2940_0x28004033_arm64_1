package i51;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.c0;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import qw2.r1;
import qw2.v0;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1034;
    public static final String NAME = "minimizeGameLive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        r1 r1Var = (r1) n0.c(r1.class);
        String appId = c0Var.getAppId();
        int i17 = c0Var.I0().a0().f72851g;
        v0 v0Var = (v0) r1Var;
        v0Var.getClass();
        o.g(appId, "appId");
        v0Var.f340651f = true;
        c0Var.I0().n();
        c0Var.a(i16, o("ok"));
    }
}
