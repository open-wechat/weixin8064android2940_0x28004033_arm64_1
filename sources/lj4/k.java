package lj4;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.jsapi.r5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class k implements h {
    @Override // lj4.h
    public void a(Context context, Bundle bundle, e eVar) {
        String string = bundle.getString("jsapi_name");
        String string2 = bundle.getString("data");
        if (string == null) {
            m2.e("MicroMsg.JsApiMMActivityTask", "jsapi is null", null);
            eVar.f(new Bundle());
            return;
        }
        try {
            ((r5) Class.forName(string).newInstance()).d(context, string2, new j(this, eVar));
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiMMActivityTask", e16, "", new Object[0]);
            eVar.f(new Bundle());
        }
    }
}
