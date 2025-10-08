package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class r1 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175243e;

    public r1(y0 y0Var, gj4.y2 y2Var) {
        this.f175243e = y0Var;
        this.f175242d = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        int i16 = y0.C1;
        int i17 = y0.G1;
        y0 y0Var = this.f175243e;
        y0Var.l5(i16, i17);
        y0Var.j5(this.f175242d, "chooseIdCard:cancel", null);
    }
}
