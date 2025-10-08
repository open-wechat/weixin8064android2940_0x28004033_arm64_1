package x61;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 169;
    public static final String NAME = "getClipboardData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        ClipboardManager clipboardManager = (ClipboardManager) a3.f181960a.getSystemService("clipboard");
        if (clipboardManager == null) {
            m2.j("MicroMsg.JsApiGetClipboardData", "getSystemService(CLIPBOARD_SERVICE) failed.", null);
            lVar.a(i16, o("fail"));
            return;
        }
        try {
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            String string = "";
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                if (itemAt.getText() != null) {
                    string = itemAt.getText().toString();
                }
            }
            HashMap map = new HashMap();
            map.put("data", string);
            lVar.a(i16, r("ok", map));
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiGetClipboardData", "invoke with appId:%s, but get Exception:%s", lVar.getAppId(), e16);
        }
    }
}
