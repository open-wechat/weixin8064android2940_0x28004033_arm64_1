package uk4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewInputFooter f373914d;

    public b(WebViewInputFooter webViewInputFooter) {
        this.f373914d = webViewInputFooter;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        WebViewInputFooter webViewInputFooter = this.f373914d;
        webViewInputFooter.f177133u = false;
        webViewInputFooter.f177123h.setVisibility(8);
        webViewInputFooter.f177123h.getClass();
        webViewInputFooter.f177128p.setImageResource(R.drawable.o1);
        webViewInputFooter.f177122g = 0;
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
