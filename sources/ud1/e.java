package ud1;

import android.animation.Animator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;

/* loaded from: classes9.dex */
public class e implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ RecyclerView f372167d;

    /* renamed from: e */
    public final /* synthetic */ h3 f372168e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f372169f;

    /* renamed from: g */
    public final /* synthetic */ f f372170g;

    public e(f fVar, RecyclerView recyclerView, h3 h3Var, Runnable runnable) {
        this.f372170g = fVar;
        this.f372167d = recyclerView;
        this.f372168e = h3Var;
        this.f372169f = runnable;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    @Override // android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAnimationEnd(android.animation.Animator r12) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ud1.e.onAnimationEnd(android.animation.Animator):void");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
