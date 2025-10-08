package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
class q3 implements com.tencent.mm.ipcinvoker.k0 {
    private q3() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int iO;
        IPCBoolean iPCBoolean = new IPCBoolean();
        try {
            iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("EnableWebviewScanQRCode"), 1);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageWebViewLongClickHelper", "isAllowScanQRCode parseInt failed", null);
            iO = 0;
        }
        iPCBoolean.f64400d = iO == 1;
        return iPCBoolean;
    }
}
