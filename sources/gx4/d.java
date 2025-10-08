package gx4;

import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public class d implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f256954a;

    public d(f fVar) {
        this.f256954a = fVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f256954a.f256957b.f256977o = false;
        m2.j("ChattingCompat", "klem animationEnd", null);
        l lVar = this.f256954a.f256957b;
        lVar.getClass();
        u0 u0Var = t0.f344539d;
        g gVar = new g(lVar);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(gVar, 60L, false);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f256954a;
        m2.j("ChattingCompat", "klem onAnimationStart onDrawed->onAnimationStart:%sms", Long.valueOf(jCurrentTimeMillis - fVar.f256956a));
        l lVar = fVar.f256957b;
        lVar.f256977o = true;
        lVar.f256974i.setTranslationX(0.0f);
        lVar.f256974i.e();
        fVar.f256957b.k(false, 0);
    }
}
