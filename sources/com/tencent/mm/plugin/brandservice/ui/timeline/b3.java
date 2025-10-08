package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes6.dex */
public final class b3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88685d;

    public b3(BizTestUI bizTestUI) {
        this.f88685d = bizTestUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = dialogInterface instanceof com.tencent.mm.ui.widget.dialog.g0 ? (com.tencent.mm.ui.widget.dialog.g0) dialogInterface : null;
        String strH = g0Var != null ? g0Var.h() : null;
        if (strH == null) {
            strH = "";
        }
        boolean zK = wk5.n0.K(strH);
        BizTestUI bizTestUI = this.f88685d;
        if (!zK) {
            bizTestUI.getClass();
            bizTestUI.h = strH;
            bizTestUI.f.A("HalfscreenWebViewTestUrl", bizTestUI.h);
        }
        AppCompatActivity context = bizTestUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!wk5.n0.y(strH, "http", false) && !wk5.n0.y(strH, "www", false)) {
            strH = bizTestUI.h;
        }
        bizTestUI.g = new com.tencent.mm.plugin.webview.ui.tools.widget.m1(context, strH, null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.0f, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, false, true, true, null, false, 0, false, 0, false, 2072575, null), 4, null);
        BizTestUI.L6(bizTestUI);
        com.tencent.mm.plugin.webview.ui.tools.widget.m1 m1Var = bizTestUI.g;
        if (m1Var != null) {
            m1Var.show();
        }
        ah0.v.T(2000L, new a3(bizTestUI));
    }
}
