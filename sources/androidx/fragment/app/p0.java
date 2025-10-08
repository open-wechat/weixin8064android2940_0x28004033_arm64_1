package androidx.fragment.app;

import android.animation.Animator;
import android.view.animation.Animation;

/* loaded from: classes12.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final Animation f7123a;

    /* renamed from: b, reason: collision with root package name */
    public final Animator f7124b;

    public p0(Animation animation) {
        this.f7123a = animation;
        this.f7124b = null;
        if (animation == null) {
            throw new IllegalStateException("Animation cannot be null");
        }
    }

    public p0(Animator animator) {
        this.f7123a = null;
        this.f7124b = animator;
        if (animator == null) {
            throw new IllegalStateException("Animator cannot be null");
        }
    }
}
