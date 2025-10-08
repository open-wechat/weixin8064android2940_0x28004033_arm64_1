package com.tencent.mm.plugin.webview.ui.tools;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class ta implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176728d;

    public ta(WebViewUI webViewUI) {
        this.f176728d = webViewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUI$29", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        WebViewUI webViewUI = this.f176728d;
        com.tencent.mm.plugin.webview.core.c3 c3Var = webViewUI.C1;
        if (c3Var != null) {
            c3Var.f171770s1.f171943a = true;
        }
        View view2 = webViewUI.f173802w;
        if (view2 != null && view2.getVisibility() == 0) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(webViewUI, R.anim.f34649bv);
            animationLoadAnimation.setAnimationListener(new sa(this));
            webViewUI.f173802w.startAnimation(animationLoadAnimation);
            View view3 = webViewUI.f173802w;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$29", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$29", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 1) {
            if (!view.hasFocus()) {
                view.requestFocus();
            }
            if (motionEvent.getAction() == 0) {
                webViewUI.f173746a2 = (int) motionEvent.getX();
                webViewUI.f173748b2 = (int) motionEvent.getY();
                com.tencent.mm.plugin.webview.core.c3 c3Var2 = webViewUI.C1;
                if (c3Var2 != null) {
                    int i16 = webViewUI.f173746a2;
                    int i17 = webViewUI.f173748b2;
                    com.tencent.mm.plugin.webview.core.s2 s2Var = c3Var2.f171770s1;
                    Point point = s2Var.f171945c;
                    if (point == null) {
                        s2Var.f171945c = new Point(i16, i17);
                    } else {
                        point.x = i16;
                        point.y = i17;
                    }
                    s2Var.f171946d = System.currentTimeMillis();
                }
            }
        }
        if (webViewUI.f173760g == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$29", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 5 || motionEvent.getAction() == 5 || motionEvent.getAction() == 261 || motionEvent.getAction() == 517) {
            if (motionEvent.getPointerCount() > 1) {
                webViewUI.f173760g.getSettings().r(true);
                webViewUI.f173760g.getSettings().N(true);
            } else {
                webViewUI.f173760g.getSettings().r(false);
                webViewUI.f173760g.getSettings().N(false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$29", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
