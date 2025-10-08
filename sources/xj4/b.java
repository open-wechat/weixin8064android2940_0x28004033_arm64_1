package xj4;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f424309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f424310e;

    public b(o oVar, WebViewUI webViewUI) {
        this.f424309d = oVar;
        this.f424310e = webViewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/snapshot/WebViewSnapshotHelper$enterSnapshotMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f424309d;
        oVar.getClass();
        WebViewUI context = this.f424310e;
        kotlin.jvm.internal.o.g(context, "context");
        if (oVar.f424325c && Math.abs(System.currentTimeMillis() - oVar.f424342t) >= 2000) {
            oVar.f424342t = System.currentTimeMillis();
            View view2 = oVar.f424335m;
            if ((view2 != null ? view2.getVisibility() : 8) == 0) {
                View view3 = oVar.f424336n;
                if (view3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/webview/snapshot/WebViewSnapshotHelper", "snapshotTipsToHighlightState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/webview/snapshot/WebViewSnapshotHelper", "snapshotTipsToHighlightState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.2f);
                    alphaAnimation.setRepeatCount(1);
                    alphaAnimation.setDuration(300L);
                    alphaAnimation.setRepeatMode(2);
                    alphaAnimation.setAnimationListener(new g(oVar));
                    view3.startAnimation(alphaAnimation);
                }
            } else {
                View view4 = oVar.f424335m;
                if (view4 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/webview/snapshot/WebViewSnapshotHelper", "snapshotTipsToHighlightState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/webview/snapshot/WebViewSnapshotHelper", "snapshotTipsToHighlightState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view5 = oVar.f424335m;
                if (view5 != null) {
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, ((Number) ((oh5.n) oVar.f424324b).getValue()).intValue() - ((Number) ((oh5.n) oVar.f424323a).getValue()).intValue(), 0.0f);
                    translateAnimation.setDuration(120L);
                    translateAnimation.setInterpolator(new LinearInterpolator());
                    translateAnimation.setAnimationListener(new h());
                    view5.startAnimation(translateAnimation);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/snapshot/WebViewSnapshotHelper$enterSnapshotMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
