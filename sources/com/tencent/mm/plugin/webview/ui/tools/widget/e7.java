package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes6.dex */
final class e7 implements com.tencent.mm.ipcinvoker.j {
    private e7() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        int i16 = ((IPCInteger) obj).f64404d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewBagService", "ipc invoke:%d", Integer.valueOf(i16));
        if (i16 == 1) {
            if (bv4.n0.c(wj4.e.class) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewBagService", "doOp ServiceManager.getService(IWebViewBagService.class) null", null);
                return;
            }
            yj4.w wVar = (yj4.w) ((wj4.e) bv4.n0.c(wj4.e.class));
            wVar.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new yj4.u(wVar));
            return;
        }
        if (i16 != 2) {
            return;
        }
        if (bv4.n0.c(wj4.e.class) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewBagService", "doOp ServiceManager.getService(IWebViewBagService.class) null", null);
            return;
        }
        yj4.w wVar2 = (yj4.w) ((wj4.e) bv4.n0.c(wj4.e.class));
        wVar2.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new yj4.v(wVar2));
    }
}
