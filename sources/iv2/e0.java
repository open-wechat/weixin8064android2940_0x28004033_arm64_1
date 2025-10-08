package iv2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e0 extends com.tencent.mm.plugin.lite.api.p {
    /* JADX WARN: Removed duplicated region for block: B:50:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void y(iv2.e0 r7, com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo r8) throws org.json.JSONException {
        /*
            r7.getClass()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            int r1 = r8.f91602f
            r2 = -1
            r3 = 1
            if (r1 == r2) goto L31
            if (r1 == r3) goto L2e
            r2 = 2
            if (r1 == r2) goto L2b
            r2 = 3
            if (r1 == r2) goto L1d
            r2 = 4
            if (r1 == r2) goto L1a
            goto L28
        L1a:
            java.lang.String r1 = "download_fail"
            goto L33
        L1d:
            java.lang.String r1 = r8.f91603g
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            if (r1 == 0) goto L28
            java.lang.String r1 = "download_succ"
            goto L33
        L28:
            java.lang.String r1 = "default"
            goto L33
        L2b:
            java.lang.String r1 = "download_pause"
            goto L33
        L2e:
            java.lang.String r1 = "downloading"
            goto L33
        L31:
            java.lang.String r1 = "api_not_support"
        L33:
            java.lang.String r2 = "download_id"
            long r4 = r8.f91600d     // Catch: java.lang.Exception -> L78
            r0.put(r2, r4)     // Catch: java.lang.Exception -> L78
            java.lang.String r2 = "state"
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L78
            boolean r1 = r8.f91611r     // Catch: java.lang.Exception -> L78
            if (r1 == 0) goto L48
            java.lang.String r1 = "reserve_for_wifi"
            r0.put(r1, r3)     // Catch: java.lang.Exception -> L78
        L48:
            long r1 = r8.f91607n     // Catch: java.lang.Exception -> L78
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L67
            long r3 = r8.f91606m     // Catch: java.lang.Exception -> L78
            r5 = 100
            long r5 = r5 * r3
            long r5 = r5 / r1
            float r3 = (float) r3     // Catch: java.lang.Exception -> L78
            r4 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 * r4
            float r1 = (float) r1     // Catch: java.lang.Exception -> L78
            float r3 = r3 / r1
            java.lang.String r1 = "progress"
            r0.put(r1, r5)     // Catch: java.lang.Exception -> L78
            java.lang.String r1 = "progress_float"
            double r2 = (double) r3     // Catch: java.lang.Exception -> L78
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L78
        L67:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L78
            r1.<init>()     // Catch: java.lang.Exception -> L78
            java.lang.String r8 = r8.f91605i     // Catch: java.lang.Exception -> L78
            r1.put(r8, r0)     // Catch: java.lang.Exception -> L78
            com.tencent.mm.plugin.lite.api.o r7 = r7.f134947f     // Catch: java.lang.Exception -> L78
            r8 = 0
            r7.d(r1, r8)     // Catch: java.lang.Exception -> L78
            goto L83
        L78:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            r8 = 0
            java.lang.String r0 = "LiteAppJsApiQueryDownloadTask"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r8)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iv2.e0.y(iv2.e0, com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo):void");
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        iv4.a.a(new d0(this, jSONObject));
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }

    public final void z(JSONObject jSONObject, LinkedList linkedList) throws JSONException {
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
                m2.e("LiteAppJsApiQueryDownloadTask", e16.getMessage(), null);
            }
        }
    }
}
