package cb1;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;

/* loaded from: classes8.dex */
public final class t0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandOptionButton f21671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Drawable f21672e;

    public t0(AppBrandOptionButton appBrandOptionButton, Drawable drawable) {
        this.f21671d = appBrandOptionButton;
        this.f21672e = drawable;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f21671d.getButtonImage().setImageDrawable(this.f21672e);
    }
}
