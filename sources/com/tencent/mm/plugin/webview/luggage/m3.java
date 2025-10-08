package com.tencent.mm.plugin.webview.luggage;

import android.view.View;
import android.webkit.WebView;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m3 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f172526d;

    public m3(w3 w3Var) {
        this.f172526d = w3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        com.tencent.xweb.d1 hitTestResult;
        int i16;
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/luggage/LuggageWebViewLongClickHelper$7", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        w3 w3Var = this.f172526d;
        w3Var.f172628a = null;
        w3Var.f172633f = null;
        w3Var.f172632e = null;
        ((ScanCodeSheetItemLogic) w3Var.f172636i).n();
        e0 e0Var = w3Var.f172637j;
        if (e0Var == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/webview/luggage/LuggageWebViewLongClickHelper$7", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        try {
            if (view instanceof WebView) {
                com.tencent.xweb.d1 hitTestResult2 = e0Var.f172146p.getHitTestResult();
                if (hitTestResult2 != null && ((i17 = hitTestResult2.f204228a) == 5 || i17 == 8)) {
                    w3Var.d(hitTestResult2);
                }
            } else if ((view instanceof MMWebView) && (hitTestResult = ((MMWebView) view).getHitTestResult()) != null && ((i16 = hitTestResult.f204228a) == 5 || i16 == 8)) {
                w3Var.c(hitTestResult);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageWebViewLongClickHelper", "onCreateContextMenu exp %s", e16.getMessage());
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/luggage/LuggageWebViewLongClickHelper$7", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
