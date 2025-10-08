package i82;

import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageView f268284d;

    /* renamed from: e */
    public final /* synthetic */ PointF f268285e;

    /* renamed from: f */
    public final /* synthetic */ PointF f268286f;

    /* renamed from: g */
    public final /* synthetic */ g f268287g;

    /* renamed from: h */
    public final /* synthetic */ long f268288h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ImageView imageView, PointF pointF, PointF pointF2, g gVar, long j16) {
        super(0);
        this.f268284d = imageView;
        this.f268285e = pointF;
        this.f268286f = pointF2;
        this.f268287g = gVar;
        this.f268288h = j16;
    }

    @Override // di5.a
    public Object invoke() {
        PointF pointF = this.f268285e;
        float f16 = pointF.x;
        ImageView imageView = this.f268284d;
        imageView.setX(f16 - (imageView.getWidth() / 2));
        imageView.setY(pointF.y - (imageView.getHeight() / 2));
        Property property = View.X;
        PointF pointF2 = this.f268286f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, pointF.x - (imageView.getWidth() / 2), pointF2.x);
        long j16 = this.f268288h;
        objectAnimatorOfFloat.setDuration(j16);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.Y, pointF.y - (imageView.getHeight() / 2), pointF2.y);
        objectAnimatorOfFloat2.setDuration(j16);
        g.a(this.f268287g, imageView, j16, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return f0.f319900a;
    }
}
