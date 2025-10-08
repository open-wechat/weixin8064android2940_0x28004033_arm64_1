package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public class x6 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ b7 f177433d;

    public x6(b7 b7Var) {
        this.f177433d = b7Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        b7 b7Var = this.f177433d;
        ViewTreeObserver viewTreeObserver = b7Var.f176968n;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                b7Var.f176968n = b7Var.f176963f.getViewTreeObserver();
            }
            b7Var.f176968n.removeGlobalOnLayoutListener(b7Var);
            b7Var.f176968n = null;
        }
        Bitmap bitmap = b7Var.f176969o;
        if (bitmap != null && !bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebMenuContainer", "bitmap recycle %s", b7Var.f176969o.toString());
            b7Var.f176969o.recycle();
        }
        d7 d7Var = b7Var.f176961d;
        if (d7Var != null) {
            com.tencent.mm.ui.widget.dialog.d.b(d7Var);
        }
    }
}
