package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d1 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ n1 f128661d;

    public d1(n1 n1Var) {
        this.f128661d = n1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        n1 n1Var = this.f128661d;
        n1Var.b(5, null);
        if (n1Var.f128702e == null || n1Var.f().getInvoke() == null) {
            return;
        }
        try {
            n1Var.f128698a.clear();
            ((ScanCodeSheetItemLogic) n1Var.f128704g).n();
            n1.a(n1Var, n1Var.f128702e.f384089c);
            n1Var.f128702e.b();
        } catch (Exception unused) {
            m2.e("MicroMsg.WebViewLongClickHelper", "cancel capture failed", null);
        }
    }
}
