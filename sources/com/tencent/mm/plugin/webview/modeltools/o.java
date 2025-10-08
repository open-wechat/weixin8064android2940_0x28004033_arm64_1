package com.tencent.mm.plugin.webview.modeltools;

/* loaded from: classes6.dex */
public class o implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f173269d;

    public o(r rVar) {
        this.f173269d = rVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        r rVar = this.f173269d;
        rVar.a(null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = rVar.f173289g;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        rVar.f173289g.t();
        rVar.f173289g = null;
    }
}
