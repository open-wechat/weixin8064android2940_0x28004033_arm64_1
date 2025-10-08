package com.tencent.mm.plugin.finder.activity.uic;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class j0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f96408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f96410g;

    public j0(c1 c1Var, int i16, int i17, int i18) {
        this.f96407d = c1Var;
        this.f96408e = i16;
        this.f96409f = i17;
        this.f96410g = i18;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        MMEditText mMEditText = this.f96407d.f96355f;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        mMEditText.setPadding(this.f96408e, this.f96409f, this.f96410g, iIntValue);
    }
}
