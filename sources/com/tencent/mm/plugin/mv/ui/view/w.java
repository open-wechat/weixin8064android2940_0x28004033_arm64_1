package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public final class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f143153d;

    /* renamed from: e */
    public final /* synthetic */ a0 f143154e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f143155f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.c0 f143156g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.c0 f143157h;

    public w(int i16, a0 a0Var, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, kotlin.jvm.internal.c0 c0Var3) {
        this.f143153d = i16;
        this.f143154e = a0Var;
        this.f143155f = c0Var;
        this.f143156g = c0Var2;
        this.f143157h = c0Var3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i16 = this.f143153d;
        int i17 = i16 + NetError.ERR_INVALID_URL;
        a0 a0Var = this.f143154e;
        if (iIntValue >= i17) {
            a0Var.f142956p = 2;
            if (a0Var.h().isStarted()) {
                return;
            }
            kotlin.jvm.internal.c0 c0Var = this.f143155f;
            if (c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            a0Var.h().cancel();
            a0Var.h().start();
            return;
        }
        float f16 = iIntValue;
        float f17 = 300;
        if (f16 >= ((i16 * 2.0f) / 3.0f) - f17) {
            a0Var.f142956p = 1;
            if (a0Var.h().isStarted()) {
                return;
            }
            kotlin.jvm.internal.c0 c0Var2 = this.f143156g;
            if (c0Var2.f292771d) {
                return;
            }
            c0Var2.f292771d = true;
            a0Var.h().cancel();
            a0Var.h().start();
            return;
        }
        if (f16 >= (i16 / 3.0f) - f17) {
            a0Var.f142956p = 0;
            if (a0Var.h().isStarted()) {
                return;
            }
            kotlin.jvm.internal.c0 c0Var3 = this.f143157h;
            if (c0Var3.f292771d) {
                return;
            }
            c0Var3.f292771d = true;
            a0Var.h().cancel();
            a0Var.h().start();
        }
    }
}
