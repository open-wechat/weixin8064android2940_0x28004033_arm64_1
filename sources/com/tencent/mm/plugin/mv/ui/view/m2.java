package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;
import org.chromium.net.NetError;

/* loaded from: classes10.dex */
public final class m2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f143081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricPreludeView f143082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f143083f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f143084g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f143085h;

    public m2(int i16, MusicMvLyricPreludeView musicMvLyricPreludeView, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, kotlin.jvm.internal.c0 c0Var3) {
        this.f143081d = i16;
        this.f143082e = musicMvLyricPreludeView;
        this.f143083f = c0Var;
        this.f143084g = c0Var2;
        this.f143085h = c0Var3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i16 = this.f143081d;
        int i17 = i16 + NetError.ERR_INVALID_URL;
        MusicMvLyricPreludeView musicMvLyricPreludeView = this.f143082e;
        if (iIntValue >= i17) {
            musicMvLyricPreludeView.f142861n = 2;
            if (musicMvLyricPreludeView.getAlphaAnimator().isStarted()) {
                return;
            }
            kotlin.jvm.internal.c0 c0Var = this.f143083f;
            if (c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            musicMvLyricPreludeView.getAlphaAnimator().cancel();
            musicMvLyricPreludeView.getAlphaAnimator().start();
            return;
        }
        float f16 = iIntValue;
        float f17 = 300;
        if (f16 >= ((i16 * 2.0f) / 3.0f) - f17) {
            musicMvLyricPreludeView.f142861n = 1;
            if (musicMvLyricPreludeView.getAlphaAnimator().isStarted()) {
                return;
            }
            kotlin.jvm.internal.c0 c0Var2 = this.f143084g;
            if (c0Var2.f292771d) {
                return;
            }
            c0Var2.f292771d = true;
            musicMvLyricPreludeView.getAlphaAnimator().cancel();
            musicMvLyricPreludeView.getAlphaAnimator().start();
            return;
        }
        if (f16 >= (i16 / 3.0f) - f17) {
            musicMvLyricPreludeView.f142861n = 0;
            if (musicMvLyricPreludeView.getAlphaAnimator().isStarted()) {
                return;
            }
            kotlin.jvm.internal.c0 c0Var3 = this.f143085h;
            if (c0Var3.f292771d) {
                return;
            }
            c0Var3.f292771d = true;
            musicMvLyricPreludeView.getAlphaAnimator().cancel();
            musicMvLyricPreludeView.getAlphaAnimator().start();
        }
    }
}
