package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class j3 implements w80.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w3 f172209a;

    public j3(w3 w3Var) {
        this.f172209a = w3Var;
    }

    @Override // w80.e2
    public void a() {
        w3 w3Var = this.f172209a;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = w3Var.f172635h;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new l3(w3Var));
    }
}
