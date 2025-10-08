package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public final class b0 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ d0 f176941d;

    public b0(d0 d0Var) {
        this.f176941d = d0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        d0 d0Var = this.f176941d;
        d0Var.f176988d.f384069b = 1;
        com.tencent.mm.ui.widget.dialog.y0 y0Var = d0Var.f176993i;
        if (y0Var != null) {
            y0Var.onDismiss();
        }
    }
}
