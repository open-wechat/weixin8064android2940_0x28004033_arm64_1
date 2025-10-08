package com.tencent.mm.plugin.webview.webcompt;

/* loaded from: classes6.dex */
public final class v extends com.tencent.matrix.lifecycle.h {
    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        f1.f177615l.removeMessages(1);
        ah0.v.V(u.f177745d);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        f1.f177615l.sendEmptyMessageDelayed(1, 10000L);
    }
}
