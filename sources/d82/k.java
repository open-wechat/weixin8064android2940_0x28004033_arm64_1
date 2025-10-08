package d82;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes13.dex */
public final class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ s f208997d;

    public k(s sVar) {
        this.f208997d = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        s sVar = this.f208997d;
        int i16 = sVar.q().top - ((int) ((sVar.q().top - sVar.s().top) * fFloatValue));
        int i17 = sVar.q().left - ((int) ((sVar.q().left - sVar.s().left) * fFloatValue));
        int iWidth = sVar.q().width() - ((int) ((sVar.q().width() - sVar.s().width()) * fFloatValue));
        int iHeight = sVar.q().height() - ((int) (fFloatValue * (sVar.q().height() - sVar.s().height())));
        RoundedCornerFrameLayout roundedCornerFrameLayout = sVar.f13038t;
        ViewGroup.LayoutParams layoutParams = roundedCornerFrameLayout != null ? roundedCornerFrameLayout.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i16;
        marginLayoutParams.leftMargin = i17;
        marginLayoutParams.width = iWidth;
        marginLayoutParams.height = iHeight;
        y72.q qVar = sVar.f209013v;
        if (qVar != null) {
            qVar.a(iWidth, iHeight);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout2 = sVar.f13038t;
        if (roundedCornerFrameLayout2 != null) {
            roundedCornerFrameLayout2.requestLayout();
        }
        m2.j(sVar.f13022e, "topMargin = " + marginLayoutParams.topMargin + " leftMargin = " + marginLayoutParams.leftMargin + " width = " + iWidth + " height = " + iHeight, null);
    }
}
