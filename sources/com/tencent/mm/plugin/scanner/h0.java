package com.tencent.mm.plugin.scanner;

import android.animation.Animator;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiCodeMaskView f149399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f149400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageQBarDataBean f149401f;

    public h0(MultiCodeMaskView multiCodeMaskView, ArrayList arrayList, ImageQBarDataBean imageQBarDataBean) {
        this.f149399d = multiCodeMaskView;
        this.f149400e = arrayList;
        this.f149401f = imageQBarDataBean;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        MultiCodeMaskView multiCodeMaskView = this.f149399d;
        e0 mMultiCodeMaskViewListener = multiCodeMaskView.getMMultiCodeMaskViewListener();
        if (mMultiCodeMaskViewListener != null) {
            mMultiCodeMaskViewListener.a(this.f149400e, this.f149401f, true);
        }
        multiCodeMaskView.a();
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
