package tt2;

import android.animation.ValueAnimator;
import android.util.Size;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Size f366989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Size f366990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TouchableGalleryScrollBar f366991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f366992g;

    public q(Size size, Size size2, TouchableGalleryScrollBar touchableGalleryScrollBar, di5.l lVar) {
        this.f366989d = size;
        this.f366990e = size2;
        this.f366991f = touchableGalleryScrollBar;
        this.f366992g = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float width = this.f366989d.getWidth();
        Size size = this.f366990e;
        float width2 = width + ((size.getWidth() - r0.getWidth()) * fFloatValue);
        float height = r0.getHeight() + ((size.getHeight() - r0.getHeight()) * fFloatValue);
        TouchableGalleryScrollBar touchableGalleryScrollBar = this.f366991f;
        touchableGalleryScrollBar.f130273p = width2;
        touchableGalleryScrollBar.f130274q = height;
        touchableGalleryScrollBar.getLayoutParams().width = (int) width2;
        touchableGalleryScrollBar.getLayoutParams().height = (int) height;
        di5.l lVar = this.f366992g;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(fFloatValue));
        }
        touchableGalleryScrollBar.requestLayout();
        touchableGalleryScrollBar.invalidate();
    }
}
