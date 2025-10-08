package pd2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.recyclerview.widget.h3;
import kotlin.jvm.internal.o;
import kr.l;

/* loaded from: classes3.dex */
public final class b implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ d f326642d;

    /* renamed from: e */
    public final /* synthetic */ h3 f326643e;

    /* renamed from: f */
    public final /* synthetic */ View f326644f;

    /* renamed from: g */
    public final /* synthetic */ AnimatorSet f326645g;

    public b(d dVar, h3 h3Var, View view, AnimatorSet animatorSet) {
        this.f326642d = dVar;
        this.f326643e = h3Var;
        this.f326644f = view;
        this.f326645g = animatorSet;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        o.g(animator, "animator");
        onAnimationEnd(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        o.g(animator, "animator");
        l.a(this.f326644f);
        this.f326645g.removeListener(this);
        d dVar = this.f326642d;
        h3 h3Var = this.f326643e;
        dVar.y(h3Var);
        dVar.f293700q.remove(h3Var);
        dVar.G();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        o.g(animator, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        o.g(animator, "animator");
        this.f326642d.C(this.f326643e);
    }
}
