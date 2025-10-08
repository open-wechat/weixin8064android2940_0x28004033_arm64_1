package f75;

import android.animation.ValueAnimator;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.jvm.internal.o;
import n75.j;

/* loaded from: classes14.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f227142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227143e;

    public a(WxRefreshLayout wxRefreshLayout, boolean z16) {
        this.f227142d = wxRefreshLayout;
        this.f227143e = z16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        WxRefreshLayout wxRefreshLayout = this.f227142d;
        if (wxRefreshLayout.A.f309351e == null || wxRefreshLayout.getHeaderPlugin() == null) {
            return;
        }
        j jVar = wxRefreshLayout.f200395z;
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        jVar.a(((Integer) animatedValue).intValue(), true, this.f227143e);
    }
}
