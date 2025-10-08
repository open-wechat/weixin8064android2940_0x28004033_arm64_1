package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes4.dex */
public interface y1 extends com.tencent.mm.ui.tools.w3 {
    static /* synthetic */ void t6(y1 y1Var, Runnable runnable, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initContentView");
        }
        if ((i16 & 1) != 0) {
            runnable = null;
        }
        ((n4) y1Var).n(runnable);
    }
}
