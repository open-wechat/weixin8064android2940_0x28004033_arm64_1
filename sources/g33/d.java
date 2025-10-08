package g33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.api.IMBNetworkService$Key;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.jsapi.network.download.MBJsEventOnDownloadTaskStateChange;
import com.tencent.mm.plugin.magicbrush.q5;
import com.tencent.mm.plugin.magicbrush.v3;
import com.tencent.mm.plugin.magicbrush.y3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import j23.r;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.h0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class d extends f33.b {

    /* renamed from: e */
    public final String f235854e = "MBJsApiCreateDownloadTask";

    public static final boolean u(d dVar, String str, String str2) {
        dVar.getClass();
        r rVarDa = ((q5) ((y3) n0.c(y3.class))).da(str, IMBNetworkService$Key.Download);
        if (rVarDa == null || !rVarDa.d(str2)) {
            return false;
        }
        m2.j(dVar.f235854e, "download abort %s", str2);
        return true;
    }

    @Override // f33.a
    public String a() {
        return "downloadTaskId";
    }

    @Override // f33.a
    public void c(a0 data, String taskId, String url, String bizName) {
        o.g(data, "data");
        o.g(taskId, "taskId");
        o.g(url, "url");
        o.g(bizName, "bizName");
        String strOptString = data.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "");
        boolean zOptBoolean = data.optBoolean("needCalcuateMd5", false);
        int iOptInt = data.optInt("timeout", ((i5) ((v3) n0.c(v3.class))).aa(bizName).f276212d);
        m2.j(this.f235854e, "bizName:" + bizName + ",configTimeout:" + iOptInt + ",url:" + url + ",dstPath:" + strOptString, null);
        r rVarDa = ((q5) ((y3) n0.c(y3.class))).da(bizName, IMBNetworkService$Key.Download);
        if (rVarDa != null) {
            rVarDa.c((h0) this.f295323a, bizName, data, iOptInt, taskId, "createDownloadTask", new c(this, bizName, taskId, zOptBoolean, strOptString));
        }
    }

    @Override // l23.c0
    public String f() {
        return "createDownloadTask";
    }

    @Override // f33.a
    public String getTaskId() {
        return ((q5) ((y3) n0.c(y3.class))).fa(IMBNetworkService$Key.Download);
    }

    public final void v(String bizName, String str, int i16, String str2) throws JSONException {
        o.g(bizName, "bizName");
        m2.s(this.f235854e, "sendFailMsg, bizName = %s, downloadTaskId = %s, errno = %d, errMsg = %s", bizName, str, Integer.valueOf(i16), str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("downloadTaskId", str);
        jSONObject.put("state", "fail");
        jSONObject.put("errno", i16);
        jSONObject.put("errMsg", str2);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        MBJsEventOnDownloadTaskStateChange mBJsEventOnDownloadTaskStateChange = new MBJsEventOnDownloadTaskStateChange();
        mBJsEventOnDownloadTaskStateChange.f139166e = string;
        t(mBJsEventOnDownloadTaskStateChange);
    }
}
