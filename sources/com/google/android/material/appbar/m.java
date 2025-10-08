package com.google.android.material.appbar;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.Resources;
import android.view.View;

/* loaded from: classes12.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f25980a = {R.attr.stateListAnimator};

    public static void a(View view, float f16) throws Resources.NotFoundException {
        int integer = view.getResources().getInteger(com.tencent.mm.R.integer.f43904d);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j16 = integer;
        stateListAnimator.addState(new int[]{R.attr.enabled, com.tencent.mm.R.attr.f35248j0, -2130969897}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j16));
        stateListAnimator.addState(new int[]{R.attr.enabled}, ObjectAnimator.ofFloat(view, "elevation", f16).setDuration(j16));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }
}
