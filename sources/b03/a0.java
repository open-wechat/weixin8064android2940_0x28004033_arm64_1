package b03;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import s00.x0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lb03/a0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class a0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppJsapiGetLocalLiveInfo", "invoke appId:" + str + ",data:" + jSONObject, null);
        boolean z17 = false;
        boolean z18 = ((v4) ((x0) n0.c(x0.class))).Xd() || ((v4) ((x0) n0.c(x0.class))).Ce();
        boolean zXd = ((v4) ((x0) n0.c(x0.class))).Xd();
        ((v4) ((x0) n0.c(x0.class))).getClass();
        v0 v0Var = nc.f334685c;
        if (v0Var != null && v0Var.V()) {
            z17 = true;
        }
        m2.j("LiteAppJsapiGetLocalLiveInfo", "get hasLive = " + z18 + ", isAnchor = " + zXd + ", isLinkMic = " + z17, null);
        HashMap map = new HashMap();
        map.put("hasLive", Boolean.valueOf(z18));
        map.put("isAnchor", Boolean.valueOf(zXd));
        map.put("isConnectingMic", Boolean.valueOf(z17));
        this.f134947f.c(map);
    }
}
