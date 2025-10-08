package com.tencent.mm.plugin.finder.convert;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class ec implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final ec f97694d = new ec();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("LikeIconAnimationHelper", "cancel runnable", null);
        ValueAnimator valueAnimator = pn2.f0.f329014b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        pn2.f0.f329014b = null;
        pn2.f0.f329015c = null;
    }
}
