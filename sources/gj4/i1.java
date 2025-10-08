package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class i1 implements ValueCallback {
    public i1(j1 j1Var) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchWAWidgetReloadDataFinish back %s", (String) obj);
    }
}
