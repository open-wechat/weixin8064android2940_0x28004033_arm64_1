package fo2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.view.indictor.FinderPageIndicatorView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import s65.o1;

/* loaded from: classes2.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderImageBanner f232331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderImageBanner finderImageBanner) {
        super(0);
        this.f232331d = finderImageBanner;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("checkPlay : onPlayComplete, scroll from:");
        FinderImageBanner finderImageBanner = this.f232331d;
        sb6.append(finderImageBanner.getFocusPosition());
        sb6.append(" to next page");
        m2.j("Finder.ImageBanner", sb6.toString(), null);
        o1 indicator = finderImageBanner.getIndicator();
        FinderPageIndicatorView finderPageIndicatorView = indicator instanceof FinderPageIndicatorView ? (FinderPageIndicatorView) indicator : null;
        if (finderPageIndicatorView != null) {
            ValueAnimator valueAnimator = finderPageIndicatorView.f124405n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            finderPageIndicatorView.f124402h = 1.0f;
            finderPageIndicatorView.invalidate();
        }
        if (finderImageBanner.f124380y && finderImageBanner.isAttachedToWindow()) {
            kotlinx.coroutines.l.d(finderImageBanner.f124381z, null, null, new a(finderImageBanner, null), 3, null);
        }
        return f0.f319900a;
    }
}
