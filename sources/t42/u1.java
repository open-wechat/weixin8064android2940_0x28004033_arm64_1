package t42;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d2 f361275d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f361276e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f361277f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(d2 d2Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(0);
        this.f361275d = d2Var;
        this.f361276e = viewGroup;
        this.f361277f = viewGroup2;
    }

    @Override // di5.a
    public Object invoke() {
        d2 d2Var = this.f361275d;
        ViewGroup viewGroup = this.f361276e;
        t1 t1Var = new t1(d2Var, viewGroup, this.f361277f);
        d2Var.getClass();
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            ObjectAnimator duration = ObjectAnimator.ofFloat(childAt, "alpha", 0.0f).setDuration(150L);
            kotlin.jvm.internal.o.f(duration, "setDuration(...)");
            arrayList.add(duration);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new j1(t1Var));
        animatorSet.start();
        return oh5.f0.f319900a;
    }
}
