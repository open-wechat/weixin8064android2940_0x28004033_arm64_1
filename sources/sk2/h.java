package sk2;

import android.animation.Animator;
import androidx.recyclerview.widget.h3;
import c75.s0;
import t42.j3;

/* loaded from: classes2.dex */
public final class h extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f356974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f356975e;

    public h(j jVar, h3 h3Var) {
        this.f356974d = jVar;
        this.f356975e = h3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f356974d.getClass();
        h3 h3Var = this.f356975e;
        s0 s0Var = h3Var instanceof s0 ? (s0) h3Var : null;
        if (s0Var != null) {
            j3.f361011x.d(s0Var, "pullDownOtherViews");
        }
    }
}
