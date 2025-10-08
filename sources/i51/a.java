package i51;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import qw2.r1;
import qw2.v;
import qw2.v0;
import qw2.x;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1031;
    public static final String NAME = "enterGameLiveRoom";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        r1 r1Var = (r1) n0.c(r1.class);
        String appId = c0Var.getAppId();
        int i17 = c0Var.I0().a0().f72851g;
        Context context = c0Var.getF139119d();
        ((v0) r1Var).getClass();
        o.g(appId, "appId");
        o.g(context, "context");
        v[] vVarArr = v.f340648d;
        GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = new GameLiveAppbrandProcessService$EnterFinderLiveRequest(appId, 0, 5, 0, null, null, 0, 0L, 250, null);
        x xVar = x.f340661a;
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, gameLiveAppbrandProcessService$EnterFinderLiveRequest, xVar, null);
        c0Var.a(i16, o("ok"));
    }
}
