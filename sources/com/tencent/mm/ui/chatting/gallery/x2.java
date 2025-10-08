package com.tencent.mm.ui.chatting.gallery;

import android.view.animation.Animation;
import com.tencent.mm.ui.chatting.gallery.view.OperationLayerWrapper;

/* loaded from: classes3.dex */
public final class x2 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ OperationLayerWrapper f189518a;

    /* renamed from: b */
    public final /* synthetic */ h3 f189519b;

    public x2(OperationLayerWrapper operationLayerWrapper, h3 h3Var) {
        this.f189518a = operationLayerWrapper;
        this.f189519b = h3Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        w2 w2Var = new w2(this.f189519b);
        OperationLayerWrapper operationLayerWrapper = this.f189518a;
        operationLayerWrapper.post(w2Var);
        operationLayerWrapper.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
