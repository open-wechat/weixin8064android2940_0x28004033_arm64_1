package lz1;

import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class q implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ w f301509a;

    public q(w wVar) {
        this.f301509a = wVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        x3.i(new p(this), 500L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
