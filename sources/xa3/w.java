package xa3;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a */
    public final Drawable f422001a;

    /* renamed from: b */
    public final Point f422002b;

    /* renamed from: c */
    public final Size f422003c;

    public w(Drawable drawable, Point position, Size size) {
        kotlin.jvm.internal.o.g(position, "position");
        kotlin.jvm.internal.o.g(size, "size");
        this.f422001a = drawable;
        this.f422002b = position;
        this.f422003c = size;
    }

    public final void a(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        imageView.setAlpha(1.0f);
        imageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Size size = this.f422003c;
        layoutParams.width = size.getWidth();
        layoutParams.height = size.getHeight();
        imageView.setLayoutParams(layoutParams);
        Point point = this.f422002b;
        imageView.setX(point.x);
        imageView.setY(point.y);
        imageView.setImageDrawable(this.f422001a);
    }

    public final Animator b(w to5, ImageView animateView, boolean z16) {
        kotlin.jvm.internal.o.g(to5, "to");
        kotlin.jvm.internal.o.g(animateView, "animateView");
        a(animateView);
        Point point = this.f422002b;
        float f16 = point.x;
        Point point2 = to5.f422002b;
        float f17 = point2.x;
        float f18 = point.y;
        float f19 = point2.y;
        Size size = this.f422003c;
        float width = size.getWidth();
        Size size2 = to5.f422003c;
        float width2 = size2.getWidth();
        float height = size.getHeight();
        float height2 = size2.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new v(this, f16, f17, f18, f19, width, width2, height, height2, animateView, z16));
        return valueAnimatorOfFloat;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.o.b(this.f422001a, wVar.f422001a) && kotlin.jvm.internal.o.b(this.f422002b, wVar.f422002b) && kotlin.jvm.internal.o.b(this.f422003c, wVar.f422003c);
    }

    public int hashCode() {
        Drawable drawable = this.f422001a;
        return ((((drawable == null ? 0 : drawable.hashCode()) * 31) + this.f422002b.hashCode()) * 31) + this.f422003c.hashCode();
    }

    public String toString() {
        return "MusicMvAnimationInfo(drawable=" + this.f422001a + ", position=" + this.f422002b + ", size=" + this.f422003c + ')';
    }
}
