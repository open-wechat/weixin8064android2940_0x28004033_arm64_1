package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n0 implements n4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180114d;

    public n0(ChatFooter chatFooter) {
        this.f180114d = chatFooter;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f180114d.getContext(), R.anim.f34695d6);
        animationLoadAnimation.setDuration(150L);
        return animationLoadAnimation;
    }
}
