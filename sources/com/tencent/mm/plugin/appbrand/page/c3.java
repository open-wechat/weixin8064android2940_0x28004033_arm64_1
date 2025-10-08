package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public class c3 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81414d;

    public c3(f3 f3Var, h7 h7Var) {
        this.f81414d = h7Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        h7 h7Var = this.f81414d;
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 38, "", com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
    }
}
