package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getDownloadWidgetTaskInfos";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        LinkedList linkedListDa = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).da();
        if (x8.L0(linkedListDa)) {
            q5Var.a(null, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = linkedListDa.iterator();
        while (it.hasNext()) {
            DownloadWidgetTaskInfo downloadWidgetTaskInfo = (DownloadWidgetTaskInfo) it.next();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("appid", downloadWidgetTaskInfo.f91864d);
                jSONObject2.put("status", downloadWidgetTaskInfo.f91866f);
                jSONObject2.put("download_id", downloadWidgetTaskInfo.f91865e);
                jSONObject2.put("progress", downloadWidgetTaskInfo.f91867g);
                jSONObject2.put("progress_float", downloadWidgetTaskInfo.f91869i);
                if (downloadWidgetTaskInfo.f91868h) {
                    jSONObject2.put("reserve_for_wifi", 1);
                }
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject2);
        }
        try {
            jSONObject.put("result", jSONArray.toString());
        } catch (JSONException unused2) {
        }
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
