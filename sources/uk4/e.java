package uk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import com.tencent.mm.ui.tools.o3;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewInputFooter f373923d;

    public e(WebViewInputFooter webViewInputFooter) {
        this.f373923d = webViewInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewInputFooter webViewInputFooter = this.f373923d;
        a45.f fVarB = a45.f.b(webViewInputFooter.f177127o);
        int i16 = webViewInputFooter.f177132t;
        fVarB.f1004f = 0;
        fVarB.f1003e = i16;
        fVarB.f1005g = o3.MODE_CHINESE_AS_1;
        fVarB.f999a = true;
        fVarB.d(new d(this));
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
