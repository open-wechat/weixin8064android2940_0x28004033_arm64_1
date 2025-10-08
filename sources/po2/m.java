package po2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;

/* loaded from: classes12.dex */
public class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTabLayout f329222d;

    public m(FinderTabLayout finderTabLayout) {
        this.f329222d = finderTabLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f329222d.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }
}
