package h75;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import n75.g;

/* loaded from: classes14.dex */
public final class b extends o75.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view) {
        super(view);
        o.g(view, "view");
    }

    @Override // o75.b, i75.b
    public ValueAnimator.AnimatorUpdateListener a(int i16) {
        if (i16 == 0) {
            return null;
        }
        if ((i16 >= 0 || !this.f317253i.canScrollHorizontally(1)) && (i16 <= 0 || !this.f317253i.canScrollHorizontally(-1))) {
            return null;
        }
        this.f317250f = i16;
        return this;
    }

    @Override // o75.b
    public g e() {
        return new a();
    }

    @Override // o75.b, android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        try {
            View view = this.f317253i;
            if (view instanceof AbsListView) {
                o.e(view, "null cannot be cast to non-null type android.widget.AbsListView");
                ((AbsListView) view).scrollListBy(iIntValue - this.f317250f);
            } else {
                view.scrollBy(iIntValue - this.f317250f, 0);
            }
        } catch (Exception e16) {
            m2.o("HRefreshCenterWrapper", "", e16);
        }
        this.f317250f = iIntValue;
    }
}
