package b03;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String string = jSONObject.toString();
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 5);
        intent.putExtra("open_finder_timeline_view_param", string);
        int i16 = vz2.j.f387522k + 1;
        vz2.j.f387522k = i16;
        vz2.j.f387523l.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387522k);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/finder/LiteAppJsApiOpenFinderTimeLineView", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/finder/LiteAppJsApiOpenFinderTimeLineView", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void q(boolean z16) throws JSONException {
        if (z16) {
            this.f134947f.b();
        } else {
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
