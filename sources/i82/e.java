package i82;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f268280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PointF f268281e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f268282f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PointF f268283g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ImageView imageView, PointF pointF, g gVar, PointF pointF2) {
        super(0);
        this.f268280d = imageView;
        this.f268281e = pointF;
        this.f268282f = gVar;
        this.f268283g = pointF2;
    }

    @Override // di5.a
    public Object invoke() {
        PointF pointF = this.f268281e;
        float f16 = pointF.x;
        ImageView imageView = this.f268280d;
        imageView.setX(f16 - (imageView.getWidth() / 2));
        imageView.setY(pointF.y - (imageView.getHeight() / 2));
        Path path = new Path();
        path.moveTo(pointF.x - (imageView.getWidth() / 2), pointF.y - (imageView.getHeight() / 2));
        float f17 = pointF.x;
        PointF pointF2 = this.f268283g;
        float f18 = pointF2.x;
        float f19 = 2;
        float fAbs = ((f17 + f18) * 0.5f) - (Math.abs(f17 - f18) / f19);
        float f26 = pointF.y;
        float f27 = pointF2.y;
        path.quadTo(fAbs, ((f26 + f27) * 0.5f) - (Math.abs(f26 - f27) / f19), pointF2.x, pointF2.y);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.X, (Property<ImageView, Float>) View.Y, path);
        objectAnimatorOfFloat.setInterpolator(g.f268289b);
        objectAnimatorOfFloat.setDuration(1650L);
        g.a(this.f268282f, imageView, 1650L, objectAnimatorOfFloat);
        return f0.f319900a;
    }
}
