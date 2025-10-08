package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* loaded from: classes12.dex */
public class q0 extends AnimationSet implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f7126d;

    /* renamed from: e, reason: collision with root package name */
    public final View f7127e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7128f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7129g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7130h;

    public q0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f7130h = true;
        this.f7126d = viewGroup;
        this.f7127e = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public boolean getTransformation(long j16, Transformation transformation) {
        this.f7130h = true;
        if (this.f7128f) {
            return !this.f7129g;
        }
        if (!super.getTransformation(j16, transformation)) {
            this.f7128f = true;
            g4.p0.a(this.f7126d, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f7128f;
        ViewGroup viewGroup = this.f7126d;
        if (z16 || !this.f7130h) {
            viewGroup.endViewTransition(this.f7127e);
            this.f7129g = true;
        } else {
            this.f7130h = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public boolean getTransformation(long j16, Transformation transformation, float f16) {
        this.f7130h = true;
        if (this.f7128f) {
            return !this.f7129g;
        }
        if (!super.getTransformation(j16, transformation, f16)) {
            this.f7128f = true;
            g4.p0.a(this.f7126d, this);
        }
        return true;
    }
}
