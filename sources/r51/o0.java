package r51;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f342257d;

    public o0(n1 n1Var, MarkerTranslateAnimator markerTranslateAnimator) {
        this.f342257d = markerTranslateAnimator;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342257d.startAnimation();
    }
}
