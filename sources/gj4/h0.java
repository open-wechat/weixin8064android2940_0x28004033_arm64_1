package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes3.dex */
public class h0 implements ValueCallback {
    public h0(m mVar) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onTingAudioStateChanged ret value: %s", (String) obj);
    }
}
