package f03;

import android.view.View;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f224822a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f224823b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f224824c;

    public h(e eVar, View view, di5.a aVar) {
        this.f224822a = eVar;
        this.f224823b = view;
        this.f224824c = aVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        e eVar = this.f224822a;
        if (kotlin.jvm.internal.o.b(eVar.f224811b, animation)) {
            View view = this.f224823b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/lite/keyboard/KeyboardAnimation$hideWithAnimation$1$1", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/lite/keyboard/KeyboardAnimation$hideWithAnimation$1$1", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            eVar.f224810a = false;
            eVar.f224813d = false;
            eVar.f224811b = null;
            di5.a aVar = this.f224824c;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
