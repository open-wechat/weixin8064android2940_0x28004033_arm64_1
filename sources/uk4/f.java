package uk4;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class f implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WebViewInputFooter f373927d;

    public f(WebViewInputFooter webViewInputFooter) {
        this.f373927d = webViewInputFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        WebViewInputFooter webViewInputFooter = this.f373927d;
        if (webViewInputFooter.f177127o.getText() == null) {
            return;
        }
        webViewInputFooter.f177127o.requestFocus();
        boolean z16 = editable.length() > 0 && editable.toString().trim().length() > 0;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(webViewInputFooter.getContext(), R.anim.d1);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(webViewInputFooter.getContext(), R.anim.d6);
        animationLoadAnimation.setDuration(150L);
        animationLoadAnimation2.setDuration(150L);
        View view = webViewInputFooter.f177125m;
        if (view == null || webViewInputFooter.f177126n == null) {
            return;
        }
        if (z16) {
            if (view.getVisibility() == 8 || webViewInputFooter.f177125m.getVisibility() == 4) {
                return;
            }
            webViewInputFooter.f177126n.startAnimation(animationLoadAnimation);
            View view2 = webViewInputFooter.f177126n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            webViewInputFooter.f177125m.startAnimation(animationLoadAnimation2);
            View view3 = webViewInputFooter.f177125m;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            if (view.getVisibility() == 0 || webViewInputFooter.f177125m.getVisibility() == 0) {
                return;
            }
            webViewInputFooter.f177125m.startAnimation(animationLoadAnimation);
            View view4 = webViewInputFooter.f177125m;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            webViewInputFooter.f177126n.startAnimation(animationLoadAnimation2);
            View view5 = webViewInputFooter.f177126n;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewInputFooter", "canSend", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        webViewInputFooter.f177126n.getParent().requestLayout();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
