package com.tencent.mm.plugin.finder.view;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public abstract class q7 {
    public static final void a(Dialog dialog, Context context) {
        WindowManager.LayoutParams attributes;
        kotlin.jvm.internal.o.g(dialog, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        int iB = b(context);
        Window window = dialog.getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.width = iB;
        attributes.gravity = 1;
    }

    public static final int b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return Math.min(com.tencent.mm.ui.nk.b(context).y, com.tencent.mm.ui.nk.b(context).x);
    }
}
