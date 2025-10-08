package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;

/* loaded from: classes4.dex */
public class y5 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        WebViewLongClickHelper$CancelRecogQBarData webViewLongClickHelper$CancelRecogQBarData = (WebViewLongClickHelper$CancelRecogQBarData) obj;
        CancelRecogImageFileEvent cancelRecogImageFileEvent = new CancelRecogImageFileEvent();
        String str = webViewLongClickHelper$CancelRecogQBarData.f173723d;
        dl.r1 r1Var = cancelRecogImageFileEvent.f51373g;
        r1Var.getClass();
        r1Var.f213968a = webViewLongClickHelper$CancelRecogQBarData.f173724e;
        cancelRecogImageFileEvent.e();
        String str2 = webViewLongClickHelper$CancelRecogQBarData.f173723d;
        com.tencent.mm.vfs.w6.h(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "RemoteCallbackRecogQBarTask invoke:" + str2, null);
    }
}
