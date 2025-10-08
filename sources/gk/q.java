package gk;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f247803d;

    public q(u uVar) {
        this.f247803d = uVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue("bg_alpha")).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue("alpha")).intValue();
        u uVar = this.f247803d;
        gf0.c cVar = uVar.B;
        cVar.getClass();
        gf0.c.f237894t.setAlpha(iIntValue2);
        gf0.c.f237890p.setAlpha(iIntValue2);
        int i16 = (int) (iIntValue2 * 0.7058824f);
        cVar.f237899g = i16;
        gf0.c.f237893s.setAlpha(i16);
        cVar.f237900h = cVar.f237899g;
        uVar.B.getClass();
        gf0.c.f237892r.setAlpha((int) (iIntValue * 0.9019608f));
        uVar.q();
    }
}
