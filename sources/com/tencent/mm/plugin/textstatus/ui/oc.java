package com.tencent.mm.plugin.textstatus.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;

/* loaded from: classes10.dex */
public final class oc {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f164222a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f164223b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f164224c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f164225d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f164226e;

    public oc(boolean z16) {
        this.f164222a = z16;
    }

    public final void a(FrameLayout frameLayout) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "scaleX", 1.2f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, "scaleY", 1.2f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.0f);
        frameLayout.setPivotX(frameLayout.getWidth() / 2.0f);
        frameLayout.setPivotY(frameLayout.getHeight() / 2.0f);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
    }

    public final void b(MMTPEffectVideoLayout mMTPEffectVideoLayout, FrameLayout frameLayout, boolean z16) {
        y64.b player;
        if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
            return;
        }
        boolean zS = ((y64.v) player).s();
        boolean z17 = this.f164224c;
        if (z16) {
            zS = zS && z17;
        }
        if (zS) {
            y64.b.h(player, false, false, 3, null);
            a(frameLayout);
        }
        this.f164224c = false;
    }
}
