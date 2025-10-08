package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;

/* loaded from: classes6.dex */
public class o5 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ z4 f176564d;

    public o5(z4 z4Var) {
        this.f176564d = z4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        z4 z4Var = this.f176564d;
        z4.b(z4Var, 5, null);
        if (z4Var.f177517e != null) {
            try {
                z4Var.f177513a.clear();
                ((ScanCodeSheetItemLogic) z4Var.f177519g).n();
                z4.d(z4Var, z4Var.f177517e.f384089c);
                z4Var.f177517e.b();
                if (z4.f177507t) {
                    return;
                }
                z4.f177505r = null;
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "cancel capture failed", null);
            }
        }
    }
}
