package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class s0 implements ValueCallback {
    public s0(m mVar) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "sys:init back %s\t", (String) obj);
    }
}
