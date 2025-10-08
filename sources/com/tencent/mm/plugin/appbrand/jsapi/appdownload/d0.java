package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class d0 implements com.tencent.mm.ipcinvoker.j {
    private d0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        LinkedList linkedListDa = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).da();
        if (x8.L0(linkedListDa)) {
            rVar.a(null);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = linkedListDa.iterator();
        while (it.hasNext()) {
            DownloadWidgetTaskInfo downloadWidgetTaskInfo = (DownloadWidgetTaskInfo) it.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("appId", downloadWidgetTaskInfo.f91864d);
                jSONObject.put("status", downloadWidgetTaskInfo.f91866f);
                jSONObject.put("downloadId", downloadWidgetTaskInfo.f91865e);
                jSONObject.put("progress", downloadWidgetTaskInfo.f91867g);
                jSONObject.put("progressFloat", downloadWidgetTaskInfo.f91869i);
                if (downloadWidgetTaskInfo.f91868h) {
                    jSONObject.put("reserveForWifi", 1);
                }
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
        }
        rVar.a(new IPCString(jSONArray.toString()));
    }
}
