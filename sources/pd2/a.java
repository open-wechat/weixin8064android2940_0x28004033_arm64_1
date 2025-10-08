package pd2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.recyclerview.widget.h3;
import kotlin.jvm.internal.o;
import kr.l;

/* loaded from: classes3.dex */
public final class a implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ d f326638d;

    /* renamed from: e */
    public final /* synthetic */ h3 f326639e;

    /* renamed from: f */
    public final /* synthetic */ View f326640f;

    /* renamed from: g */
    public final /* synthetic */ AnimatorSet f326641g;

    public a(d dVar, h3 h3Var, View view, AnimatorSet animatorSet) {
        this.f326638d = dVar;
        this.f326639e = h3Var;
        this.f326640f = view;
        this.f326641g = animatorSet;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        o.g(animator, "animator");
        onAnimationEnd(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        o.g(animator, "animator");
        l.a(this.f326640f);
        this.f326641g.removeListener(this);
        d dVar = this.f326638d;
        h3 h3Var = this.f326639e;
        dVar.h(h3Var);
        dVar.f293698o.remove(h3Var);
        dVar.G();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        o.g(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        o.g(animator, "animator");
        this.f326638d.getClass();
    }
}
