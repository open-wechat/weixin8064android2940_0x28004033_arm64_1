package uk4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewInputFooter f373912d;

    public a(WebViewInputFooter webViewInputFooter) {
        this.f373912d = webViewInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewInputFooter webViewInputFooter = this.f373912d;
        if (webViewInputFooter.f177122g == 0) {
            webViewInputFooter.f177130r.hideVKB();
            if (!webViewInputFooter.f177131s) {
                webViewInputFooter.f177127o.requestFocus();
            }
            webViewInputFooter.c();
            webViewInputFooter.f177128p.setImageResource(R.raw.icons_outlined_emoji);
            webViewInputFooter.f177122g = 1;
            webViewInputFooter.f177133u = false;
        } else {
            webViewInputFooter.f177133u = false;
            webViewInputFooter.f177127o.requestFocus();
            webViewInputFooter.f177130r.showVKB();
            webViewInputFooter.b();
            webViewInputFooter.f177122g = 0;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
