package com.tencent.mm.ui;

import android.view.animation.Animation;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;

/* loaded from: classes7.dex */
public class g9 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ LiveTalkRoomTipsBar f195527a;

    public g9(LiveTalkRoomTipsBar liveTalkRoomTipsBar) {
        this.f195527a = liveTalkRoomTipsBar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        LiveTalkRoomTipsBar liveTalkRoomTipsBar = this.f195527a;
        liveTalkRoomTipsBar.f185299e.setVisibility(8);
        if (liveTalkRoomTipsBar.f185310s) {
            return;
        }
        liveTalkRoomTipsBar.f185299e.setVisibility(8);
        liveTalkRoomTipsBar.setVisibility(8);
        liveTalkRoomTipsBar.setRootTipsBarBackground(false);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_room_live_bar_flashing, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveExptConfig", "ChatRoomBarFlashingSwitch: " + zNa, null);
        if (zNa) {
            ((FinderLiveOnliveWidget) liveTalkRoomTipsBar.f185312u).e();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
