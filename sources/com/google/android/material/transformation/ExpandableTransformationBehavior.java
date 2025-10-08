package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import fa.b;

/* loaded from: classes12.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: e, reason: collision with root package name */
    public AnimatorSet f26259e;

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public boolean w(View view, View view2, boolean z16, boolean z17) {
        AnimatorSet animatorSet = this.f26259e;
        boolean z18 = animatorSet != null;
        if (z18) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetX = x(view, view2, z16, z18);
        this.f26259e = animatorSetX;
        animatorSetX.addListener(new b(this));
        this.f26259e.start();
        if (!z17) {
            this.f26259e.end();
        }
        return true;
    }

    public abstract AnimatorSet x(View view, View view2, boolean z16, boolean z17);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
