package dd0;

import android.animation.Animator;
import com.tencent.pigeon.flutter_pag.PAGViewListenerApi;

/* loaded from: classes12.dex */
public final class k implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ t f210148d;

    /* renamed from: e */
    public final /* synthetic */ long f210149e;

    public k(t tVar, long j16) {
        this.f210148d = tVar;
        this.f210149e = j16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        PAGViewListenerApi pAGViewListenerApi = this.f210148d.f210183l;
        kotlin.jvm.internal.o.d(pAGViewListenerApi);
        pAGViewListenerApi.onAnimationCancel(this.f210149e, g.f210144d);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        t tVar = this.f210148d;
        if (tVar.f210184m) {
            return;
        }
        tVar.f210186o = 0L;
        PAGViewListenerApi pAGViewListenerApi = tVar.f210183l;
        kotlin.jvm.internal.o.d(pAGViewListenerApi);
        pAGViewListenerApi.onAnimationEnd(this.f210149e, h.f210145d);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        PAGViewListenerApi pAGViewListenerApi = this.f210148d.f210183l;
        kotlin.jvm.internal.o.d(pAGViewListenerApi);
        pAGViewListenerApi.onAnimationRepeat(this.f210149e, i.f210146d);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        PAGViewListenerApi pAGViewListenerApi = this.f210148d.f210183l;
        kotlin.jvm.internal.o.d(pAGViewListenerApi);
        pAGViewListenerApi.onAnimationStart(this.f210149e, j.f210147d);
    }
}
