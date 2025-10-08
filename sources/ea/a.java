package ea;

import android.animation.ValueAnimator;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes6.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TabLayout f219915d;

    public a(TabLayout tabLayout) {
        this.f219915d = tabLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f219915d.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }
}
