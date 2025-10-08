package v95;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class e implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ g f380494d;

    public e(g gVar) {
        this.f380494d = gVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        m2.j("MicroMsg.WcPayKeyBoard", "show keyboard anim end", null);
        g gVar = this.f380494d;
        if (!gVar.f380497d) {
            gVar.f380498e.f200457r.setVisibility(0);
            gVar.f380498e.f200463x.setVisibility(4);
        }
        if (gVar.f380498e.E != null) {
            m2.j("MicroMsg.WcPayKeyBoard", "do nextAction", null);
            gVar.f380498e.E.run();
            gVar.f380498e.E = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        g gVar = this.f380494d;
        gVar.f380498e.f200462w.setVisibility(0);
        if (gVar.f380497d) {
            gVar.f380498e.f200457r.setVisibility(0);
        } else {
            gVar.f380498e.f200457r.setVisibility(4);
        }
    }
}
