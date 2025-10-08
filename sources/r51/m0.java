package r51;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f342160d;

    public m0(n1 n1Var, MarkerTranslateAnimator markerTranslateAnimator) {
        this.f342160d = markerTranslateAnimator;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342160d.cancelAnimation();
    }
}
