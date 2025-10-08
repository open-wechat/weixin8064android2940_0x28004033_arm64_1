package com.tencent.mm.ui.conversation;

import android.view.animation.Animation;
import com.tencent.mm.ui.te;

/* loaded from: classes9.dex */
public class v implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseConversationUI f195246a;

    public v(BaseConversationUI baseConversationUI) {
        this.f195246a = baseConversationUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        BaseConversationUI baseConversationUI = this.f195246a;
        baseConversationUI.isAnimating = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "klem animationEnd", null);
        te.f196678d.b();
        BaseConversationUI.access$900(baseConversationUI);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        BaseConversationUI baseConversationUI = this.f195246a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "klem onAnimationStart onDrawed->onAnimationStart:%sms", Long.valueOf(jCurrentTimeMillis - baseConversationUI.onDrawStart));
        baseConversationUI.isAnimating = true;
        BaseConversationUI.access$800(baseConversationUI);
        baseConversationUI.K6(false, 0);
    }
}
