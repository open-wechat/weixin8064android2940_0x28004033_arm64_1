package t42;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class y4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f361386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361387e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(ValueAnimator valueAnimator, View view) {
        super(0);
        this.f361386d = valueAnimator;
        this.f361387e = view;
    }

    @Override // di5.a
    public Object invoke() {
        Object animatedValue = this.f361386d.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f16 != null) {
            float fFloatValue = f16.floatValue();
            View view = this.f361387e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(fFloatValue));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$animateSetViewAlpha$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$animateSetViewAlpha$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        return oh5.f0.f319900a;
    }
}
