package d75;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f208673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f208674e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f208675f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f208676g;

    public f(i iVar, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f208673d = iVar;
        this.f208674e = h3Var;
        this.f208675f = viewPropertyAnimator;
        this.f208676g = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        o.g(animator, "animator");
        this.f208675f.setListener(null);
        this.f208676g.setTranslationY(0.0f);
        View view = this.f208676g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/recyclerview/anim/FoldItemAnimator$animateRemove$2$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/view/recyclerview/anim/FoldItemAnimator$animateRemove$2$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f208673d.y(this.f208674e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        o.g(animator, "animator");
        super.onAnimationStart(animator);
        this.f208673d.C(this.f208674e);
    }
}
