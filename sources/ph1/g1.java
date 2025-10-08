package ph1;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import g4.v2;

/* loaded from: classes6.dex */
public final class g1 implements g4.n0 {

    /* renamed from: a */
    public final /* synthetic */ h1 f327189a;

    public g1(h1 h1Var) {
        this.f327189a = h1Var;
    }

    @Override // g4.n0
    public final v2 a(View view, v2 insets) {
        kotlin.jvm.internal.o.g(view, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(insets, "insets");
        int i16 = insets.a(8).f419671d;
        h1 h1Var = this.f327189a;
        int paddingBottom = h1Var.f327197o.getPaddingBottom();
        m2.j("FluentBottomSheet", "imeBottom=" + i16 + ", paddingBottom=" + paddingBottom, null);
        if (i16 == paddingBottom) {
            return insets;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(paddingBottom, i16);
        valueAnimatorOfInt.addUpdateListener(new f1(h1Var));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.start();
        return insets;
    }
}
