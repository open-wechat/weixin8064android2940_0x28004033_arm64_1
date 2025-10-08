package i51;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import j20.u;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import qw2.o0;
import qw2.r1;
import qw2.v;
import qw2.v0;

/* loaded from: classes8.dex */
public class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1033;
    public static final String NAME = "shareGameLive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        int iOptInt = jSONObject.optInt("type", 0);
        if (iOptInt == 1) {
            r1 r1Var = (r1) n0.c(r1.class);
            String appId = c0Var.getAppId();
            int i17 = c0Var.I0().a0().f72851g;
            Context context = c0Var.getF139119d();
            j jVar = new j(this, c0Var, i16);
            v0 v0Var = (v0) r1Var;
            v0Var.getClass();
            o.g(appId, "appId");
            o.g(context, "context");
            v0Var.f340655m = jVar;
            if (((u) n0.c(u.class)).fa(appId, i17).booleanValue()) {
                v[] vVarArr = v.f340648d;
                GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = new GameLiveAppbrandProcessService$EnterFinderLiveRequest(appId, 0, 3, 0, null, null, 0, 0L, 250, null);
                qw2.n0 n0Var = qw2.n0.f340629a;
                Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
                AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, gameLiveAppbrandProcessService$EnterFinderLiveRequest, n0Var, null);
                return;
            }
            return;
        }
        if (iOptInt != 2) {
            c0Var.a(i16, o("fail:unknown type,invalid input"));
            return;
        }
        r1 r1Var2 = (r1) n0.c(r1.class);
        String appId2 = c0Var.getAppId();
        int i18 = c0Var.I0().a0().f72851g;
        Context context2 = c0Var.getF139119d();
        ((v0) r1Var2).getClass();
        o.g(appId2, "appId");
        o.g(context2, "context");
        if (((u) n0.c(u.class)).fa(appId2, i18).booleanValue()) {
            v[] vVarArr2 = v.f340648d;
            GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest2 = new GameLiveAppbrandProcessService$EnterFinderLiveRequest(appId2, 0, 2, 0, null, null, 0, 0L, 250, null);
            o0 o0Var = o0.f340630a;
            Map map2 = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(context2, AppBrandProcessProxyUI.class, gameLiveAppbrandProcessService$EnterFinderLiveRequest2, o0Var, null);
        }
        c0Var.a(i16, o("ok"));
    }
}
