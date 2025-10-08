package com.tencent.mm.plugin.voiceprint.ui;

import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a1 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f166175a;

    public a1(b1 b1Var) {
        this.f166175a = b1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        m2.j("MicroMsg.VoiceViewAnimationHelper", "next end", null);
        f1 f1Var = this.f166175a.f166178a;
        if (f1Var != null) {
            f1Var.a();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
