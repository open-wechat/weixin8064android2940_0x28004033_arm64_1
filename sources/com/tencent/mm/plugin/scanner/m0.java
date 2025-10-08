package com.tencent.mm.plugin.scanner;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes3.dex */
public final class m0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f149426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149427e;

    public m0(int i16, MultiCodeMaskView multiCodeMaskView) {
        this.f149426d = i16;
        this.f149427e = multiCodeMaskView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        x3.i(new l0(this.f149426d, this.f149427e), 50L);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
