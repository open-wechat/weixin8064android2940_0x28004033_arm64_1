package g33;

import com.tencent.mm.plugin.magicbrush.api.IMBNetworkService$Key;
import com.tencent.mm.plugin.magicbrush.jsapi.network.download.MBJsEventOnCDNDownloadTaskStateChange;
import com.tencent.mm.plugin.magicbrush.q5;
import com.tencent.mm.plugin.magicbrush.y3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import j23.r;
import j23.s;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.h0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes8.dex */
public final class e extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f235855e = "MBJsApiOperateCDNDownloadTask";

    @Override // l23.c0
    public String f() {
        return "operateCDNDownloadTask";
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        o.g(data, "data");
        String strOptString = data.optString("downloadTaskId");
        boolean zK0 = x8.K0(strOptString);
        String str = this.f235855e;
        if (zK0) {
            m2.j(str, "downloadTaskId is null or nil", null);
            r().invoke(h(300005, "downloadTaskId is null or nil"));
            return;
        }
        String strOptString2 = data.optString("operationType");
        if (x8.K0(strOptString2)) {
            m2.j(str, "operationType is null", null);
            r().invoke(h(300005, "operationType is null"));
            return;
        }
        String instanceName = e().f302069a;
        o.g(instanceName, "instanceName");
        String strO0 = n0.o0(instanceName, "-", instanceName);
        if (!o.b(strOptString2, "abort")) {
            m2.j(str, "unknown operationType", null);
            r().invoke(h(300005, "unknown operationType"));
            return;
        }
        r rVarAa = ((q5) ((y3) bv4.n0.c(y3.class))).aa(strO0, IMBNetworkService$Key.CDNDownload);
        if (rVarAa == null) {
            m2.j(str, "get download task error", null);
            r().invoke(h(300004, "get download task error"));
            return;
        }
        s sVarA = rVarAa.a(strOptString);
        if (sVarA == null) {
            m2.j(str, "downloadWorker is null %s", strOptString);
            r().invoke(h(300004, "get download worker error"));
            return;
        }
        rVarAa.b(sVarA);
        HashMap map = new HashMap();
        map.put("downloadTaskId", strOptString);
        r().invoke(l(map));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("downloadTaskId", strOptString);
        jSONObject.put("state", "fail");
        jSONObject.put("errno", 303305);
        jSONObject.put("errMsg", "fail:abort download");
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        MBJsEventOnCDNDownloadTaskStateChange mBJsEventOnCDNDownloadTaskStateChange = new MBJsEventOnCDNDownloadTaskStateChange();
        mBJsEventOnCDNDownloadTaskStateChange.f139166e = string;
        h0 h0Var = (h0) this.f295323a;
        if (h0Var != null) {
            h0Var.C(mBJsEventOnCDNDownloadTaskStateChange);
        }
    }
}
