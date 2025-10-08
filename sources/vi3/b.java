package vi3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f382476d;

    public b(s sVar) {
        this.f382476d = sVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation, z16);
        s sVar = this.f382476d;
        Object value = ((oh5.n) sVar.f382696h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        sVar.m((TextView) value);
        s.a(sVar, sVar.c());
        View viewD = sVar.d();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin$hideUnFoldIndicatorWithAni$1", "onAnimationEnd", "(Landroid/animation/Animator;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewD, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin$hideUnFoldIndicatorWithAni$1", "onAnimationEnd", "(Landroid/animation/Animator;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
