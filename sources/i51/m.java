package i51;

import android.content.Context;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import jd.o;
import org.json.JSONObject;
import qw2.p0;
import qw2.r1;
import qw2.v;
import qw2.v0;

/* loaded from: classes8.dex */
public class m extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1029;
    public static final String NAME = "startGameLive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws ExecutionException, InterruptedException {
        c0 c0Var = (c0) lVar;
        jd.g gVar = (jd.g) c0Var.l0().P0(jd.g.class);
        if (gVar != null) {
            ((o) gVar).S(true, false, new kd.c());
        }
        String path = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        String reportInfo = jSONObject.optString("reportInfo", "");
        r1 r1Var = (r1) n0.c(r1.class);
        String appId = c0Var.getAppId();
        int i17 = c0Var.I0().a0().f72851g;
        Context f139119d = c0Var.getF139119d();
        int i18 = ((v0) ((r1) n0.c(r1.class))).f340656n;
        long j16 = ((v0) ((r1) n0.c(r1.class))).f340657o;
        ((v0) r1Var).getClass();
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        v[] vVarArr = v.f340648d;
        GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = new GameLiveAppbrandProcessService$EnterFinderLiveRequest(appId, i17, 0, 0, path, reportInfo, i18, j16, 8, null);
        p0 p0Var = new p0(f139119d);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, gameLiveAppbrandProcessService$EnterFinderLiveRequest, p0Var, null);
        c0Var.a(i16, o("ok"));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
