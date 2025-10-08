package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class t2 {
    public static int a(String str) {
        if ("fail".equals(str)) {
            return 809;
        }
        if ("cancel".equals(str)) {
            return 810;
        }
        if ("fail_network_not_wifi".equals(str) || "network_not_wifi".equals(str)) {
            return 104;
        }
        if ("network_not_connected".equals(str)) {
            return 803;
        }
        if ("sdcard_not_ready".equals(str)) {
            return 804;
        }
        if ("has_not_enough_space".equals(str)) {
            return 710;
        }
        return "invalid_downloadid".equals(str) ? 808 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo r7, hx.n1 r8) throws org.json.JSONException {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            int r1 = r7.f91602f
            r2 = -1
            r3 = 1
            if (r1 == r2) goto L34
            if (r1 == r3) goto L31
            r2 = 2
            if (r1 == r2) goto L2e
            r2 = 3
            if (r1 == r2) goto L20
            r2 = 4
            if (r1 == r2) goto L1d
            r2 = 5
            if (r1 == r2) goto L1a
            goto L2b
        L1a:
            java.lang.String r1 = "download_removed"
            goto L36
        L1d:
            java.lang.String r1 = "download_fail"
            goto L36
        L20:
            java.lang.String r1 = r7.f91603g
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            if (r1 == 0) goto L2b
            java.lang.String r1 = "download_succ"
            goto L36
        L2b:
            java.lang.String r1 = "default"
            goto L36
        L2e:
            java.lang.String r1 = "download_pause"
            goto L36
        L31:
            java.lang.String r1 = "downloading"
            goto L36
        L34:
            java.lang.String r1 = "api_not_support"
        L36:
            java.lang.String r2 = "downloadId"
            long r4 = r7.f91600d     // Catch: java.lang.Exception -> L72
            r0.put(r2, r4)     // Catch: java.lang.Exception -> L72
            java.lang.String r2 = "state"
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L72
            boolean r1 = r7.f91611r     // Catch: java.lang.Exception -> L72
            if (r1 == 0) goto L4d
            java.lang.String r1 = "reserve_for_wifi"
            r0.put(r1, r3)     // Catch: java.lang.Exception -> L72
        L4d:
            long r1 = r7.f91607n     // Catch: java.lang.Exception -> L72
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L6e
            long r3 = r7.f91606m     // Catch: java.lang.Exception -> L72
            r5 = 100
            long r5 = r5 * r3
            long r5 = r5 / r1
            float r7 = (float) r3     // Catch: java.lang.Exception -> L72
            r3 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 * r3
            float r1 = (float) r1     // Catch: java.lang.Exception -> L72
            float r7 = r7 / r1
            java.lang.String r1 = "progress"
            r0.put(r1, r5)     // Catch: java.lang.Exception -> L72
            java.lang.String r1 = "progress_float"
            double r2 = (double) r7     // Catch: java.lang.Exception -> L72
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L72
        L6e:
            r8.c(r0)     // Catch: java.lang.Exception -> L72
            goto L7d
        L72:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            r8 = 0
            java.lang.String r0 = "MicroMsg.MBJsApiGameDownloadManager"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r8)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.downloader.model.t2.b(com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo, hx.n1):void");
    }

    public static void c(JSONObject jSONObject, LinkedList linkedList) throws JSONException {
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
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MBJsApiGameDownloadManager", e16.getMessage(), null);
            }
        }
    }
}
