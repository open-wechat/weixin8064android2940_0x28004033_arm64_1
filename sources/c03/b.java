package c03;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("videoUrl", "");
        if (x8.K0(strOptString)) {
            this.f134947f.a("videoUrl is null");
            return;
        }
        String strOptString2 = jSONObject.optString("thumbUrl", "");
        if (x8.K0(strOptString2)) {
            this.f134947f.a("thumbUrl is null");
            return;
        }
        HashMap map = new HashMap();
        map.put("videoUrl", strOptString);
        map.put("thumbUrl", strOptString2);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 7);
        intent.putExtra("download_game_video_params", map);
        int i16 = vz2.j.f387526o + 1;
        vz2.j.f387526o = i16;
        vz2.j.f387527p.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387526o);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/gamecenter/LiteAppJsApiDownloadGameVideo", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/gamecenter/LiteAppJsApiDownloadGameVideo", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void j(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 1137) {
            if (i17 != -1) {
                this.f134947f.a("cancel");
                return;
            }
            String stringExtra = intent.getStringExtra("ret_info");
            if ("0".equals(stringExtra)) {
                this.f134947f.b();
            } else {
                this.f134947f.a(stringExtra);
            }
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
