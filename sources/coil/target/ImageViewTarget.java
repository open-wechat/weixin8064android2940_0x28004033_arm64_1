package coil.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.lifecycle.y;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import x6.a;
import y6.f;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcoil/target/ImageViewTarget;", "Lx6/a;", "Landroid/widget/ImageView;", "Ly6/f;", "Landroidx/lifecycle/f;", "view", "<init>", "(Landroid/widget/ImageView;)V", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes10.dex */
public class ImageViewTarget implements a, f, androidx.lifecycle.f {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f25616d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f25617e;

    public ImageViewTarget(ImageView view) {
        o.g(view, "view");
        this.f25616d = view;
    }

    @Override // x6.b
    public void a(Drawable result) {
        o.g(result, "result");
        d(result);
    }

    @Override // x6.b
    public void b(Drawable drawable) {
        d(drawable);
    }

    @Override // x6.b
    public void c(Drawable drawable) {
        d(drawable);
    }

    public void d(Drawable drawable) {
        ImageView imageView = this.f25616d;
        Object drawable2 = imageView.getDrawable();
        Animatable animatable = drawable2 instanceof Animatable ? (Animatable) drawable2 : null;
        if (animatable != null) {
            animatable.stop();
        }
        imageView.setImageDrawable(drawable);
        e();
    }

    public void e() {
        Object drawable = this.f25616d.getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.f25617e) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImageViewTarget) {
                if (o.b(this.f25616d, ((ImageViewTarget) obj).f25616d)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f25616d.hashCode();
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onStart(y owner) {
        o.g(owner, "owner");
        this.f25617e = true;
        e();
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onStop(y owner) {
        o.g(owner, "owner");
        this.f25617e = false;
        e();
    }

    public String toString() {
        return "ImageViewTarget(view=" + this.f25616d + ')';
    }
}
