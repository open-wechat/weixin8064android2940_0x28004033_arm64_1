package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class u1 implements ValueCallback {
    public u1(m mVar) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "sys:attach_runOn3rd_apis back %s\t", (String) obj);
    }
}
