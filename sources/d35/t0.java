package d35;

import android.animation.ObjectAnimator;

/* loaded from: classes3.dex */
public final class t0 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f207968d;

    public t0(d1 d1Var) {
        this.f207968d = d1Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimator;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactBottomMenuUIC", "height:%s", Integer.valueOf(i16));
        d1 d1Var = this.f207968d;
        ObjectAnimator objectAnimator2 = d1Var.f207843n;
        if ((objectAnimator2 != null && objectAnimator2.isRunning()) && (objectAnimator = d1Var.f207843n) != null) {
            objectAnimator.cancel();
        }
        if (i16 > 0) {
            if (!(d1Var.I3().o().getTranslationY() == 0.0f)) {
                d1Var.I3().o().setTranslationY(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(d1Var.I3().o(), "translationY", 0.0f, -i16);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(d1Var.I3().o(), "translationY", d1Var.I3().o().getTranslationY(), 0.0f);
        }
        d1Var.f207843n = objectAnimatorOfFloat;
        ObjectAnimator objectAnimator3 = d1Var.f207843n;
        if (objectAnimator3 != null) {
            objectAnimator3.setDuration(200L);
        }
        ObjectAnimator objectAnimator4 = d1Var.f207843n;
        if (objectAnimator4 != null) {
            objectAnimator4.setInterpolator(new r4.b());
        }
        ObjectAnimator objectAnimator5 = d1Var.f207843n;
        if (objectAnimator5 != null) {
            objectAnimator5.addUpdateListener(s0.f207961d);
        }
        ObjectAnimator objectAnimator6 = d1Var.f207843n;
        if (objectAnimator6 != null) {
            objectAnimator6.start();
        }
    }
}
