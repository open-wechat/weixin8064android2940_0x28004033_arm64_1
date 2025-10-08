package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes.dex */
public class e0 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ g0 f172269d;

    public e0(g0 g0Var) {
        this.f172269d = g0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f172269d.h("cancel", null);
    }
}
