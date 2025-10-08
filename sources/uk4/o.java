package uk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.ui.tools.o3;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewRedesignInputFooter f373933d;

    public o(WebViewRedesignInputFooter webViewRedesignInputFooter) {
        this.f373933d = webViewRedesignInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373933d;
        a45.f fVarB = a45.f.b(webViewRedesignInputFooter.f177142o);
        int i16 = webViewRedesignInputFooter.f177152y;
        if (i16 <= 0) {
            i16 = Integer.MAX_VALUE;
        }
        fVarB.f1004f = 0;
        fVarB.f1003e = i16;
        fVarB.f1005g = o3.MODE_CHINESE_AS_3;
        fVarB.f999a = true;
        fVarB.d(new j(webViewRedesignInputFooter));
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
