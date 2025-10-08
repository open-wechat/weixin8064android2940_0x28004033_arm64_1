package kj0;

import android.view.View;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collections;
import mj0.n;

/* loaded from: classes2.dex */
public final class e implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f290506a;

    public e(n nVar) {
        this.f290506a = nVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        n nVar = this.f290506a;
        View viewB = nVar != null ? nVar.b() : null;
        if (viewB == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/loader/impr/DefaultImageLoaderAnimation$onLoadCompleted$1$1", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewB.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewB, "com/tencent/mm/loader/impr/DefaultImageLoaderAnimation$onLoadCompleted$1$1", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
