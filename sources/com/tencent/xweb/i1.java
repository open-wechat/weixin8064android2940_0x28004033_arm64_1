package com.tencent.xweb;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.ServiceConnection;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import gg5.w3;

/* loaded from: classes6.dex */
public class i1 extends MutableContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public zf5.f f204287a;

    @Override // android.content.MutableContextWrapper
    public void setBaseContext(Context context) {
        zf5.i iVarC;
        zf5.h hVarG;
        Object bridge;
        super.setBaseContext(context);
        w3.f("WebViewContextWrapper", "setBaseContext, context:" + context + ", webViewType:" + WebView.getCurrentModuleWebCoreType());
        zf5.f fVar = this.f204287a;
        if (!(fVar instanceof bg5.i0) || (iVarC = zf5.j.c(f1.WV_KIND_PINUS)) == null || (hVarG = iVarC.g()) == null) {
            return;
        }
        bg5.h0 h0Var = ((bg5.i0) fVar).f15764f;
        if (h0Var == null) {
            w3.c("PinusWebView", "getPinusBridge, mWebview is null");
            bridge = null;
        } else {
            bridge = h0Var.getBridge();
        }
        hVarG.invokeRuntimeChannel(CodecError.RESET_CODECEXCEPTION, new Object[]{bridge});
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) {
        try {
            super.unbindService(serviceConnection);
        } catch (IllegalArgumentException e16) {
            w3.c("WebViewContextWrapper", "XWebContextWrapper unbindService IllegalArgumentException:" + e16);
        }
    }
}
