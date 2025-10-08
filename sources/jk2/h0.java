package jk2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;

/* loaded from: classes.dex */
public final class h0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f280563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f280564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f280565f;

    public h0(m0 m0Var, boolean z16, di5.a aVar) {
        this.f280563d = m0Var;
        this.f280564e = z16;
        this.f280565f = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("Finder.DynamicIconResService", "tv onAnimationEnd", null);
        super.onAnimationEnd(animation, z16);
        m0 m0Var = this.f280563d;
        q2 q2Var = m0Var.f280593f;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        m0Var.f280593f = kotlinx.coroutines.l.d(y0.b(), null, null, new g0(this.f280564e, this.f280565f, null), 3, null);
    }
}
