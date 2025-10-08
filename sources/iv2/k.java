package iv2;

import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class k extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        LinkedList linkedListDa = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).da();
        if (x8.L0(linkedListDa)) {
            this.f134947f.b();
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = linkedListDa.iterator();
        while (it.hasNext()) {
            DownloadWidgetTaskInfo downloadWidgetTaskInfo = (DownloadWidgetTaskInfo) it.next();
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("appid", downloadWidgetTaskInfo.f91864d);
                jSONObject3.put("status", downloadWidgetTaskInfo.f91866f);
                jSONObject3.put("download_id", downloadWidgetTaskInfo.f91865e);
                jSONObject3.put("progress", downloadWidgetTaskInfo.f91867g);
                jSONObject3.put("progress_float", downloadWidgetTaskInfo.f91869i);
                if (downloadWidgetTaskInfo.f91868h) {
                    jSONObject3.put("reserve_for_wifi", 1);
                }
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject3);
        }
        try {
            jSONObject2.put("result", jSONArray.toString());
        } catch (JSONException unused2) {
        }
        this.f134947f.d(jSONObject2, false);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
