package com.tencent.mm.plugin.webview.ui.tools;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class rb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176676d;

    public rb(WebViewUI webViewUI) {
        this.f176676d = webViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUI$50", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebViewUI webViewUI = this.f176676d;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(webViewUI, R.anim.f34649bv);
        animationLoadAnimation.setAnimationListener(new qb(this));
        webViewUI.f173802w.startAnimation(animationLoadAnimation);
        View view2 = webViewUI.f173802w;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$50", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$50", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$50", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
