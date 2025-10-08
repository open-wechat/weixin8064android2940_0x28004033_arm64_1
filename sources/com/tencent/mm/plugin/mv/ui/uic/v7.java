package com.tencent.mm.plugin.mv.ui.uic;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class v7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f142689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f142691f;

    public v7(int i16, int i17, View view) {
        this.f142689d = i16;
        this.f142690e = i17;
        this.f142691f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator value) {
        View viewFindViewById;
        kotlin.jvm.internal.o.g(value, "value");
        float animatedFraction = value.getAnimatedFraction();
        float f16 = this.f142689d + ((this.f142690e - r0) * animatedFraction);
        View view = this.f142691f;
        ViewGroup.LayoutParams layoutParams = (view == null || (viewFindViewById = view.findViewById(R.id.ojy)) == null) ? null : viewFindViewById.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) f16;
        }
        View viewFindViewById2 = view != null ? view.findViewById(R.id.ojy) : null;
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setLayoutParams(layoutParams);
    }
}
