package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewPropertyAnimator;

/* loaded from: classes2.dex */
public final class zn implements com.tencent.mm.plugin.finder.view.z4 {

    /* renamed from: d */
    public boolean f128508d;

    /* renamed from: e */
    public final /* synthetic */ lo f128509e;

    public zn(lo loVar) {
        this.f128509e = loVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.z4
    public void c(int i16, int i17) {
        if (this.f128508d) {
            return;
        }
        lo loVar = this.f128509e;
        if (i17 == 0) {
            this.f128508d = true;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = loVar.B3().f429292d.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            loVar.B3().f429292d.animate().alpha(0.0f).setDuration(120L).setListener(new xn(loVar, this)).start();
            return;
        }
        if (i16 == 0) {
            this.f128508d = true;
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = loVar.B3().f429292d.animate();
            if (viewPropertyAnimatorAnimate2 != null) {
                viewPropertyAnimatorAnimate2.cancel();
            }
            loVar.B3().f429292d.setVisibility(0);
            loVar.B3().f429292d.setAlpha(0.0f);
            loVar.B3().f429292d.animate().alpha(1.0f).setDuration(200L).setListener(new yn(loVar, this)).start();
        }
    }
}
