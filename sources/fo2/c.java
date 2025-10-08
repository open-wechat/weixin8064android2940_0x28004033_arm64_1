package fo2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.view.indictor.FinderPageIndicatorView;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;
import s65.o1;

/* loaded from: classes2.dex */
public final class c extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ FinderImageBanner f232332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderImageBanner finderImageBanner) {
        super(2);
        this.f232332d = finderImageBanner;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        o1 indicator = this.f232332d.getIndicator();
        FinderPageIndicatorView finderPageIndicatorView = indicator instanceof FinderPageIndicatorView ? (FinderPageIndicatorView) indicator : null;
        if (finderPageIndicatorView != null) {
            float f16 = jLongValue / jLongValue2;
            ValueAnimator valueAnimator = finderPageIndicatorView.f124405n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            finderPageIndicatorView.f124402h = f16;
            finderPageIndicatorView.invalidate();
        }
        return f0.f319900a;
    }
}
