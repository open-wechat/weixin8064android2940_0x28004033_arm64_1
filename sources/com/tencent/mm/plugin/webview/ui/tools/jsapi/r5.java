package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class r5 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175248e;

    public r5(y0 y0Var, gj4.y2 y2Var) {
        this.f175248e = y0Var;
        this.f175247d = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f175248e.j5(this.f175247d, "chooseImage:cancel", null);
    }
}
