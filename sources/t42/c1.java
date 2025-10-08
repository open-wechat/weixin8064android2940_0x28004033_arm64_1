package t42;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f360819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360820e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(f1 f1Var, c75.s0 s0Var) {
        super(0);
        this.f360819d = f1Var;
        this.f360820e = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f360819d;
        View view = f1Var.W;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.argb(0, 161, 161, 161), Color.argb(255, 161, 161, 161)});
        gradientDrawable.setCornerRadius(this.f360820e.f20431e.getResources().getDimension(R.dimen.f36459bj));
        View view2 = f1Var.W;
        if (view2 != null) {
            view2.setBackground(gradientDrawable);
        }
        View view3 = f1Var.W;
        ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = 0;
        }
        View view4 = f1Var.W;
        if (view4 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar = f1Var.T;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, finderHorizontalLongVideoPlayerSeekBar != null ? finderHorizontalLongVideoPlayerSeekBar.getWidth() : 0);
        valueAnimatorOfInt.addUpdateListener(new z0(f1Var));
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new a1(f1Var));
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfInt, valueAnimatorOfFloat);
        animatorSet.addListener(new b1(f1Var));
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        animatorSet.setStartDelay(((Number) ((o32.g) ((oh5.n) a20.P4).getValue()).p()).longValue() * 1000);
        animatorSet.start();
        f1Var.f360902x0 = animatorSet;
        return oh5.f0.f319900a;
    }
}
