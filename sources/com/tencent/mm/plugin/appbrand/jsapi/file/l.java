package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class l {

    /* renamed from: a */
    public com.tencent.mm.plugin.appbrand.jsapi.j0 f76317a;

    static {
        Map map = t.f76343a;
    }

    public final v a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, JSONObject jSONObject) {
        String strC = c(jSONObject);
        return x8.K0(strC) ? new v("fail invalid path", new Object[0]) : !lVar.c(this.f76317a.k(), c0Var) ? new v("fail:interrupted", new Object[0]) : b(lVar, strC, jSONObject);
    }

    public abstract v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject);

    public String c(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, null);
        if (x8.K0(strOptString)) {
            strOptString = jSONObject.optString("dirPath", null);
        }
        return x8.K0(strOptString) ? jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, null) : strOptString;
    }
}
