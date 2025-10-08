package fo3;

import android.animation.Animator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductListLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class a1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanProductListLayout f232357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f232358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f232359f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f232360g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f232361h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f232362i;

    public a1(ScanProductListLayout scanProductListLayout, int i16, int i17, int i18, boolean z16, di5.l lVar) {
        this.f232357d = scanProductListLayout;
        this.f232358e = i16;
        this.f232359f = i17;
        this.f232360g = i18;
        this.f232361h = z16;
        this.f232362i = lVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ScanProductListLayout scanProductListLayout = this.f232357d;
        scanProductListLayout.setAnimating(false);
        int i16 = this.f232359f;
        int i17 = this.f232358e;
        int i18 = i17 - i16;
        boolean z16 = this.f232361h;
        int i19 = this.f232360g;
        if (z16) {
            i19 -= i18;
        }
        scanProductListLayout.g(i17, i19);
        this.f232362i.invoke(1);
        m2.e("MicroMsg.ScanProductListLayout", "onAnimationEnd", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
