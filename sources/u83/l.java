package u83;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class l extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c93.d f371510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f371511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f371512f;

    public l(c93.d dVar, Bitmap bitmap, a0 a0Var) {
        this.f371510d = dVar;
        this.f371511e = bitmap;
        this.f371512f = a0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        x3.h(new k(this.f371512f));
        c93.d dVar = this.f371510d;
        if (dVar != null) {
            c93.d.b(dVar, this.f371511e, 0, 2, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        c93.d dVar = this.f371510d;
        if (dVar != null) {
            c93.d.d(dVar, this.f371511e, false, 0, 6, null);
        }
    }
}
