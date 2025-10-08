package a55;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ View f1301d;

    /* renamed from: e */
    public final /* synthetic */ n f1302e;

    public b(View view, n nVar) {
        this.f1301d = view;
        this.f1302e = nVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        ViewGroup viewGroup;
        o.g(animation, "animation");
        super.onAnimationEnd(animation);
        View view = this.f1301d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/banner/PushBanner$dismissBanner$1$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/widget/banner/PushBanner$dismissBanner$1$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n nVar = this.f1302e;
        View view2 = nVar.f1325d;
        if (view2 != null && (viewGroup = nVar.f1324c) != null) {
            if (viewGroup != null) {
                viewGroup.removeView(view2);
            }
            nVar.f1325d = null;
        }
        ViewManager viewManager = nVar.f1322a;
        if (viewManager != null) {
            viewManager.removeView(this.f1301d);
        }
        nVar.f1322a = null;
        nVar.f1330i = null;
    }
}
