package d15;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f207518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f207519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f207520f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f207521g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Rect f207522h;

    public l(v vVar, float f16, float f17, FrameLayout frameLayout, Rect rect) {
        this.f207518d = vVar;
        this.f207519e = f16;
        this.f207520f = f17;
        this.f207521g = frameLayout;
        this.f207522h = rect;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        v vVar = this.f207518d;
        g gVar = vVar.f207550a;
        gVar.A++;
        float animatedFraction = gVar.f207479a != b.f207474e ? animator.getAnimatedFraction() : 1.0f - animator.getAnimatedFraction();
        float f16 = 1.0f - animatedFraction;
        float f17 = (this.f207519e * f16) + animatedFraction;
        float f18 = (this.f207520f * f16) + animatedFraction;
        FrameLayout frameLayout = this.f207521g;
        RectF rectFA = v.a(vVar, frameLayout.getWidth(), frameLayout.getHeight(), f17, f18);
        h hVar = vVar.f207550a.f207484f;
        if (hVar != null) {
            float animatedFraction2 = animator.getAnimatedFraction();
            Rect rect = new Rect();
            rectFA.roundOut(rect);
            hVar.d(animatedFraction2, rect, this.f207522h, vVar);
        }
        if (frameLayout instanceof d) {
            float[] fArr = vVar.f207550a.f207504z;
            ((d) frameLayout).a(rectFA, fArr[0], fArr[1], fArr[2], fArr[3]);
            frameLayout.invalidate();
        }
        h hVar2 = vVar.f207550a.f207484f;
        if (hVar2 != null) {
            hVar2.onAnimationUpdate(animator);
        }
    }
}
