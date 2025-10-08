package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes6.dex */
final class e0 implements com.tencent.mm.ipcinvoker.j {
    private e0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        WebViewClipBoardHelper$ClipBoardDataWrapper webViewClipBoardHelper$ClipBoardDataWrapper = (WebViewClipBoardHelper$ClipBoardDataWrapper) obj;
        if (webViewClipBoardHelper$ClipBoardDataWrapper != null) {
            yo3.a.INSTANCE.f8(3, webViewClipBoardHelper$ClipBoardDataWrapper.f173181d, webViewClipBoardHelper$ClipBoardDataWrapper.f173182e, webViewClipBoardHelper$ClipBoardDataWrapper.f173183f, webViewClipBoardHelper$ClipBoardDataWrapper.f173184g);
        } else {
            m2.e("MicroMsg.WebViewClipBoardHelper", "InvokeTask, mm received invalid data", null);
        }
    }
}
