package ua2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import oh5.f0;
import us4.n;

/* loaded from: classes13.dex */
public final class h implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f371664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RipperAnimateView f371665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f371666f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f371667g;

    public h(a aVar, RipperAnimateView ripperAnimateView, c0 c0Var, n nVar) {
        this.f371664d = aVar;
        this.f371665e = ripperAnimateView;
        this.f371666f = c0Var;
        this.f371667g = nVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        RipperAnimateView ripperAnimateView = this.f371665e;
        d dVar = ripperAnimateView.f105839f;
        if (dVar == null) {
            o.o("initData");
            throw null;
        }
        a aVar = this.f371664d;
        aVar.b(dVar);
        ripperAnimateView.f105837d.add(aVar);
        if (ripperAnimateView.f105842i) {
            return;
        }
        c0 c0Var = this.f371666f;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f371667g.a(f0.f319900a);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
