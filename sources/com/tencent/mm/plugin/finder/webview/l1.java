package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.r1;

/* loaded from: classes4.dex */
public class l1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        WebViewLongClickHelper$CancelRecogQBarData webViewLongClickHelper$CancelRecogQBarData = (WebViewLongClickHelper$CancelRecogQBarData) obj;
        CancelRecogImageFileEvent cancelRecogImageFileEvent = new CancelRecogImageFileEvent();
        String str = webViewLongClickHelper$CancelRecogQBarData.f128609d;
        r1 r1Var = cancelRecogImageFileEvent.f51373g;
        r1Var.getClass();
        r1Var.f213968a = webViewLongClickHelper$CancelRecogQBarData.f128610e;
        cancelRecogImageFileEvent.e();
        String str2 = webViewLongClickHelper$CancelRecogQBarData.f128609d;
        w6.h(str2);
        m2.j("MicroMsg.WebViewLongClickHelper", "RemoteCallbackRecogQBarTask invoke:" + str2, null);
    }
}
