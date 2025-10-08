package t42;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d2 f361214d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f361215e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f361216f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(d2 d2Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(0);
        this.f361214d = d2Var;
        this.f361215e = viewGroup;
        this.f361216f = viewGroup2;
    }

    @Override // di5.a
    public Object invoke() {
        g1 g1Var = d2.f360847w;
        this.f361214d.getClass();
        ViewGroup viewGroup = this.f361215e;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "resetChildView", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(childAt, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "resetChildView", "(Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        viewGroup.setVisibility(8);
        ViewGroup viewGroup2 = this.f361216f;
        viewGroup2.setVisibility(0);
        viewGroup2.setAlpha(1.0f);
        ArrayList arrayList2 = new ArrayList();
        int childCount2 = viewGroup2.getChildCount();
        for (int i17 = 0; i17 < childCount2; i17++) {
            View childAt2 = viewGroup2.getChildAt(i17);
            kotlin.jvm.internal.o.f(childAt2, "getChildAt(...)");
            ObjectAnimator duration = ObjectAnimator.ofFloat(childAt2, "alpha", 1.0f).setDuration(150L);
            kotlin.jvm.internal.o.f(duration, "setDuration(...)");
            arrayList2.add(duration);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList2);
        animatorSet.addListener(new k1(null));
        animatorSet.start();
        return oh5.f0.f319900a;
    }
}
