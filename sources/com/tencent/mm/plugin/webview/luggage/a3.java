package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public class a3 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f172108d;

    public a3(w3 w3Var) {
        this.f172108d = w3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        w3 w3Var = this.f172108d;
        if (w3Var.f172634g != null) {
            try {
                w3Var.f172630c = 0;
                w3Var.f172628a = null;
                ((ScanCodeSheetItemLogic) w3Var.f172636i).n();
                String str = w3Var.f172634g.f384089c;
                w3Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("type", 2);
                bundle.putString("img_path", str);
                com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, LuggageWebViewLongClickHelper$QBarLogicTask.class, null);
                w3Var.f172634g.b();
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageWebViewLongClickHelper", "cancel capture failed", null);
            }
        }
    }
}
