package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class k3 extends r5 {
    /* JADX WARN: Removed duplicated region for block: B:51:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(com.tencent.mm.plugin.webview.luggage.jsapi.k3 r8, com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo r9, com.tencent.mm.plugin.webview.luggage.jsapi.q5 r10) throws org.json.JSONException {
        /*
            r8.getClass()
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            int r0 = r9.f91602f
            r1 = -1
            r2 = 1
            if (r0 == r1) goto L31
            if (r0 == r2) goto L2e
            r1 = 2
            if (r0 == r1) goto L2b
            r1 = 3
            if (r0 == r1) goto L1d
            r1 = 4
            if (r0 == r1) goto L1a
            goto L28
        L1a:
            java.lang.String r0 = "download_fail"
            goto L33
        L1d:
            java.lang.String r0 = r9.f91603g
            boolean r0 = com.tencent.mm.vfs.w6.k(r0)
            if (r0 == 0) goto L28
            java.lang.String r0 = "download_succ"
            goto L33
        L28:
            java.lang.String r0 = "default"
            goto L33
        L2b:
            java.lang.String r0 = "download_pause"
            goto L33
        L2e:
            java.lang.String r0 = "downloading"
            goto L33
        L31:
            java.lang.String r0 = "api_not_support"
        L33:
            r1 = 0
            java.lang.String r3 = "download_id"
            long r4 = r9.f91600d     // Catch: java.lang.Exception -> L6d
            r8.put(r3, r4)     // Catch: java.lang.Exception -> L6d
            java.lang.String r3 = "state"
            r8.put(r3, r0)     // Catch: java.lang.Exception -> L6d
            boolean r0 = r9.f91611r     // Catch: java.lang.Exception -> L6d
            if (r0 == 0) goto L4a
            java.lang.String r0 = "reserve_for_wifi"
            r8.put(r0, r2)     // Catch: java.lang.Exception -> L6d
        L4a:
            long r2 = r9.f91607n     // Catch: java.lang.Exception -> L6d
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L69
            long r4 = r9.f91606m     // Catch: java.lang.Exception -> L6d
            r6 = 100
            long r6 = r6 * r4
            long r6 = r6 / r2
            float r9 = (float) r4     // Catch: java.lang.Exception -> L6d
            r0 = 1120403456(0x42c80000, float:100.0)
            float r9 = r9 * r0
            float r0 = (float) r2     // Catch: java.lang.Exception -> L6d
            float r9 = r9 / r0
            java.lang.String r0 = "progress"
            r8.put(r0, r6)     // Catch: java.lang.Exception -> L6d
            java.lang.String r0 = "progress_float"
            double r2 = (double) r9     // Catch: java.lang.Exception -> L6d
            r8.put(r0, r2)     // Catch: java.lang.Exception -> L6d
        L69:
            r10.a(r1, r8)     // Catch: java.lang.Exception -> L6d
            goto L77
        L6d:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.String r9 = "MicroMsg.JsApiQueryDownloadTask"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r8, r1)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.luggage.jsapi.k3.f(com.tencent.mm.plugin.webview.luggage.jsapi.k3, com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo, com.tencent.mm.plugin.webview.luggage.jsapi.q5):void");
    }

    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQueryDownloadTask", "invokeInMM", null);
        try {
            iv4.a.a(new j3(this, new JSONObject(str), q5Var));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiQueryDownloadTask", "paras data error: " + e16.getMessage(), null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void g(JSONObject jSONObject, LinkedList linkedList) throws JSONException {
        if (x8.L0(linkedList)) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("download_id", -1);
                jSONObject2.put("state", "default");
                jSONObject.put(str, jSONObject2);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiQueryDownloadTask", e16.getMessage(), null);
            }
        }
    }
}
