package com.tencent.mm.pluginsdk.ui.tools;

import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public class o4 implements ValueCallback {
    public o4(MiniQBReaderUI miniQBReaderUI) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "updateRetCallback onReceiveValue ret = %d", (Integer) obj);
    }
}
