package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes6.dex */
public class u4 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z4 f172446e;

    public u4(z4 z4Var, String str) {
        this.f172446e = z4Var;
        this.f172445d = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 1, 28, 0, this.f172445d);
        this.f172446e.f172507e.a("cancel", null);
    }
}
