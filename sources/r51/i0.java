package r51;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;

/* loaded from: classes11.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MarkerTranslateAnimator f342129d;

    public i0(n1 n1Var, MarkerTranslateAnimator markerTranslateAnimator) {
        this.f342129d = markerTranslateAnimator;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342129d.cancelAnimation();
    }
}
