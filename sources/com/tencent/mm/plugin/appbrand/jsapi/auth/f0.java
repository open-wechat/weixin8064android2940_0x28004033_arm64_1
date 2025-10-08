package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes8.dex */
public final class f0 {
    public f0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, String content, String positiveBtnText, String negativeBtnText, l0 positivePerformer, DialogInterface.OnDismissListener onDismissListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(positiveBtnText, "positiveBtnText");
        kotlin.jvm.internal.o.g(negativeBtnText, "negativeBtnText");
        kotlin.jvm.internal.o.g(positivePerformer, "positivePerformer");
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(content);
        r1Var.n(positiveBtnText);
        if (negativeBtnText.length() > 0) {
            r1Var.j(negativeBtnText);
        }
        r1Var.c(d0.f74967a, new e0(positivePerformer));
        r1Var.e(onDismissListener);
        r1Var.o();
        r1Var.f198589c.k(-2, negativeBtnText.length() > 0);
        r1Var.f198589c.k(-1, positiveBtnText.length() > 0);
    }
}
