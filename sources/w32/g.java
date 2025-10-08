package w32;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.k2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h3 f388799d;

    /* renamed from: e */
    public final /* synthetic */ boolean f388800e;

    /* renamed from: f */
    public final /* synthetic */ h f388801f;

    /* renamed from: g */
    public final /* synthetic */ ViewPropertyAnimator f388802g;

    /* renamed from: h */
    public final /* synthetic */ h0 f388803h;

    public g(h3 h3Var, boolean z16, h hVar, ViewPropertyAnimator viewPropertyAnimator, h0 h0Var) {
        this.f388799d = h3Var;
        this.f388800e = z16;
        this.f388801f = hVar;
        this.f388802g = viewPropertyAnimator;
        this.f388803h = h0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("cancel: ");
        h3 h3Var = this.f388799d;
        sb6.append(h3Var.hashCode());
        sb6.append(' ');
        sb6.append(h3Var.getAdapterPosition());
        sb6.append(" liveFeed: ");
        sb6.append(this.f388800e);
        m2.j("RecyclerFadeInDownAnimator", sb6.toString(), null);
        View itemView = h3Var.itemView;
        o.f(itemView, "itemView");
        this.f388801f.K(itemView);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f388802g.setListener(null);
        h hVar = this.f388801f;
        h3 h3Var = this.f388799d;
        hVar.y(h3Var);
        hVar.f293700q.remove(h3Var);
        hVar.G();
        View itemView = h3Var.itemView;
        o.f(itemView, "itemView");
        hVar.K(itemView);
        StringBuilder sb6 = new StringBuilder("remove onAnimationEnd recover animate originAnimate: ");
        h0 h0Var = this.f388803h;
        sb6.append(h0Var.f292782d);
        sb6.append("  ");
        sb6.append(h3Var.hashCode());
        sb6.append(' ');
        sb6.append(h3Var.getAdapterPosition());
        sb6.append(" liveFeed: ");
        sb6.append(this.f388800e);
        m2.j("RecyclerFadeInDownAnimator", sb6.toString(), null);
        hVar.f388804t.setItemAnimator((k2) h0Var.f292782d);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("onAnimationStart: ");
        h3 h3Var = this.f388799d;
        sb6.append(h3Var.hashCode());
        sb6.append(' ');
        sb6.append(h3Var.getAdapterPosition());
        sb6.append(" liveFeed: ");
        sb6.append(this.f388800e);
        m2.j("RecyclerFadeInDownAnimator", sb6.toString(), null);
        this.f388801f.C(h3Var);
    }
}
