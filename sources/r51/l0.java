package r51;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f342151d;

    public l0(n1 n1Var, MarkerTranslateAnimator markerTranslateAnimator) {
        this.f342151d = markerTranslateAnimator;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342151d.startAnimation();
    }
}
