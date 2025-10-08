package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getAppDownloadStatus";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        if (q5Var == null || context == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        LinkedList linkedListDa = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).da();
        if (linkedListDa != null) {
            ArrayList<DownloadWidgetTaskInfo> arrayList = new ArrayList();
            for (Object obj : linkedListDa) {
                String str2 = ((DownloadWidgetTaskInfo) obj).f91864d;
                if (!(str2 == null || str2.length() == 0)) {
                    arrayList.add(obj);
                }
            }
            for (DownloadWidgetTaskInfo downloadWidgetTaskInfo : arrayList) {
                kotlin.jvm.internal.o.d(downloadWidgetTaskInfo);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("appId", downloadWidgetTaskInfo.f91864d);
                String str3 = downloadWidgetTaskInfo.f91866f;
                if (str3 != null) {
                    switch (str3.hashCode()) {
                        case -1211129254:
                            if (str3.equals("downloading")) {
                                jSONArray4.put(jSONObject2);
                                break;
                            } else {
                                break;
                            }
                        case 31448181:
                            if (str3.equals("download_fail")) {
                                jSONArray3.put(jSONObject2);
                                break;
                            } else {
                                break;
                            }
                        case 31854489:
                            if (str3.equals("download_succ")) {
                                jSONArray2.put(jSONObject2);
                                break;
                            } else {
                                break;
                            }
                        case 984140671:
                            if (str3.equals("download_pause")) {
                                jSONArray.put(jSONObject2);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
        jSONObject.put("DownloadedTaskList", jSONArray2);
        jSONObject.put("PausedTaskList", jSONArray);
        jSONObject.put("RunningTaskList", jSONArray4);
        jSONObject.put("FailedTaskList", jSONArray3);
        q5Var.a(null, jSONObject);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
