package fo3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductListLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class b1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f232368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f232369e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f232370f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ScanProductListLayout f232371g;

    public b1(int i16, int i17, boolean z16, ScanProductListLayout scanProductListLayout) {
        this.f232368d = i16;
        this.f232369e = i17;
        this.f232370f = z16;
        this.f232371g = scanProductListLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i16 = iIntValue - this.f232368d;
        boolean z16 = this.f232370f;
        int i17 = this.f232369e;
        if (z16) {
            i17 -= i16;
        }
        m2.j("MicroMsg.ScanProductListLayout", "smoothScrollTo  onAnimationUpdate  value:" + iIntValue + ", currentPaddingBottom:" + i17, null);
        int i18 = ScanProductListLayout.C;
        this.f232371g.g(iIntValue, i17);
    }
}
