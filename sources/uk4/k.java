package uk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f373929d;

    /* renamed from: e */
    public final /* synthetic */ WebViewRedesignInputFooter f373930e;

    public k(WebViewRedesignInputFooter webViewRedesignInputFooter, View view) {
        this.f373930e = webViewRedesignInputFooter;
        this.f373929d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f373929d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("MicroMsg.WebViewInputFooter", "keyboard hide inputShadowView", null);
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373930e;
        webViewRedesignInputFooter.b();
        webViewRedesignInputFooter.f177142o.clearComposingText();
        webViewRedesignInputFooter.f177142o.setText("");
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
