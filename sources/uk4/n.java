package uk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewRedesignInputFooter f373932d;

    public n(WebViewRedesignInputFooter webViewRedesignInputFooter) {
        this.f373932d = webViewRedesignInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373932d;
        if (webViewRedesignInputFooter.f177137g == 0) {
            webViewRedesignInputFooter.f177137g = 1;
            m2.j("MicroMsg.WebViewInputFooter", "setGeneralViewComponent, hideVKB", null);
            webViewRedesignInputFooter.f177149v.hideVKB();
            if (!webViewRedesignInputFooter.f177150w) {
                webViewRedesignInputFooter.f177142o.requestFocus();
            }
            webViewRedesignInputFooter.j();
        } else {
            webViewRedesignInputFooter.f177137g = 0;
            webViewRedesignInputFooter.f177142o.requestFocus();
            m2.j("MicroMsg.WebViewInputFooter", "setGeneralViewComponent, showVKB", null);
            webViewRedesignInputFooter.i();
            webViewRedesignInputFooter.c(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
