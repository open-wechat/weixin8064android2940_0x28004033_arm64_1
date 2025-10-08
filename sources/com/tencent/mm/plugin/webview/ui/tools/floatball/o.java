package com.tencent.mm.plugin.webview.ui.tools.floatball;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public abstract class o {
    public static final MMWebView a(BallInfo ballInfo) {
        h0 h0Var = h0.f174146a;
        String key = ballInfo.f87637g;
        kotlin.jvm.internal.o.f(key, "key");
        c3 c3VarC = h0Var.c(key);
        if (c3VarC != null) {
            return c3VarC.f171880a;
        }
        return null;
    }
}
