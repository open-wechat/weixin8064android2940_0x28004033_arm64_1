package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class e7 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a6 f174056d;

    public e7(a6 a6Var) {
        this.f174056d = a6Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        a6 a6Var = this.f174056d;
        a6Var.f173843i.f384069b = 1;
        if (!a6Var.c().V7() || a6Var.c().f173806x0 == null) {
            return;
        }
        a6Var.c().f173806x0.t0(true, false);
    }
}
