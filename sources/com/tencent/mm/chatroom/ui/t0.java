package com.tencent.mm.chatroom.ui;

import android.R;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class t0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ LinearLayout f61531a;

    /* renamed from: b */
    public final /* synthetic */ ChatroomInfoUI f61532b;

    public t0(ChatroomInfoUI chatroomInfoUI, LinearLayout linearLayout) {
        this.f61532b = chatroomInfoUI;
        this.f61531a = linearLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        ChatroomInfoUI chatroomInfoUI = this.f61532b;
        ViewGroup viewGroup = (ViewGroup) chatroomInfoUI.getWindow().findViewById(R.id.content);
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(viewGroup == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "remove cover view now. contentView is null [%b]", objArr);
        if (viewGroup != null) {
            viewGroup.removeView(this.f61531a);
        }
        chatroomInfoUI.getListView().setTranscriptMode(chatroomInfoUI.W);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
