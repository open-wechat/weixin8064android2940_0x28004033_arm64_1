package com.tencent.mm.plugin.finder.webview;

import android.view.View;
import android.webkit.WebView;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a1 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ n1 f128626d;

    public a1(n1 n1Var) {
        this.f128626d = n1Var;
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
        ie0.a.b("com/tencent/mm/plugin/finder/webview/WebViewLongClickHelper$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        vk4.h0 h0Var = new vk4.h0();
        n1 n1Var = this.f128626d;
        n1Var.f128705h = h0Var;
        h0Var.f384007e = 1;
        h0Var.f384003a = System.currentTimeMillis();
        n1Var.f128698a.clear();
        n1Var.f128701d = null;
        n1Var.f128700c = null;
        ((ScanCodeSheetItemLogic) n1Var.f128704g).n();
        if (n1Var.f().getWebView() == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/webview/WebViewLongClickHelper$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        if (!n1Var.h()) {
            try {
                if (view instanceof WebView) {
                    com.tencent.xweb.d1 hitTestResult2 = n1Var.f().getWebView().getHitTestResult();
                    if (hitTestResult2 != null && ((i17 = hitTestResult2.f204228a) == 5 || i17 == 8)) {
                        n1Var.k(hitTestResult2);
                    }
                } else if ((view instanceof MMWebView) && (hitTestResult = ((MMWebView) view).getHitTestResult()) != null && ((i16 = hitTestResult.f204228a) == 5 || i16 == 8)) {
                    n1Var.j(hitTestResult);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewLongClickHelper", "onCreateContextMenu exp %s", e16.getMessage());
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/webview/WebViewLongClickHelper$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
