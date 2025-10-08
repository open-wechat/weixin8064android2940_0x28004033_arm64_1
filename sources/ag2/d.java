package ag2;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f3137d;

    public d(i iVar) {
        this.f3137d = iVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        i iVar = this.f3137d;
        iVar.getClass();
        Runnable runnable = iVar.f3156p;
        q3 q3Var = iVar.f3155o;
        if (runnable != null) {
            q3Var.removeCallbacks(runnable);
            iVar.f3156p = null;
        }
        h hVar = new h(iVar);
        iVar.f3156p = hVar;
        q3Var.postDelayed(hVar, 0L);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        View view = this.f3137d.f3143c;
        if (view != null) {
            view.setTag(R.id.f42454k64, "loading");
        }
    }
}
