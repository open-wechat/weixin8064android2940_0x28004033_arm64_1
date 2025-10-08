package b82;

import android.animation.Animator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import kotlin.jvm.internal.o;
import y72.n;

/* loaded from: classes13.dex */
public abstract class b extends a implements a82.a {

    /* renamed from: p */
    public n f13030p;

    /* renamed from: q */
    public ViewGroup f13031q;

    /* renamed from: r */
    public e82.a f13032r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        o.g(context, "context");
    }

    @Override // a82.a
    public void a(e82.a params) {
        o.g(params, "params");
        this.f13031q = params.f219749b;
        this.f13032r = params;
        l();
    }

    @Override // a82.a
    public void c() {
    }

    @Override // a82.a
    public void f(di5.a onAnimationEndCallback) {
        o.g(onAnimationEndCallback, "onAnimationEndCallback");
        u(onAnimationEndCallback);
    }

    @Override // b82.a, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        o.g(p06, "p0");
        super.onAnimationEnd(p06);
        p();
    }

    public final ImageView v() {
        ImageView imageView = new ImageView(this.f13021d);
        if (w()) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        return imageView;
    }

    public final boolean w() {
        n nVar = this.f13030p;
        o.d(nVar);
        return nVar.f432760g >= 1.0f;
    }
}
