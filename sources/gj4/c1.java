package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class c1 implements ValueCallback {
    public c1(m mVar) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "sys:bridged back %s\t", (String) obj);
    }
}
