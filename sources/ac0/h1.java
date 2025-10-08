package ac0;

import com.tencent.mm.autogen.events.JsapiResultEvent;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.event.IEvent;
import dl.zh;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class h1 extends com.tencent.mm.sdk.event.n {
    public h1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException, NumberFormatException, UnsupportedEncodingException {
        JsapiResultEvent jsapiResultEvent = (JsapiResultEvent) iEvent;
        if (!(jsapiResultEvent instanceof JsapiResultEvent)) {
            return false;
        }
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarB = h8.b();
        zh zhVar = jsapiResultEvent.f51796g;
        y0VarB.mmOnActivityResult(zhVar.f214742a, zhVar.f214743b, zhVar.f214744c);
        return true;
    }
}
