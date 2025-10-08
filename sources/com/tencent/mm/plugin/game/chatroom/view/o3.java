package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;

/* loaded from: classes7.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final View f130845d;

    /* renamed from: e, reason: collision with root package name */
    public final View f130846e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JoinChatRoomConfirmView f130847f;

    public o3(JoinChatRoomConfirmView joinChatRoomConfirmView, View view, View view2) {
        this.f130847f = joinChatRoomConfirmView;
        this.f130845d = view;
        this.f130846e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JoinChatRoomConfirmView joinChatRoomConfirmView = this.f130847f;
        joinChatRoomConfirmView.f130588h.removeAllViews();
        View view = this.f130845d;
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = this.f130846e;
        if (measuredWidth + (view2 != null ? view2.getMeasuredWidth() : 0) > joinChatRoomConfirmView.f130588h.getMeasuredWidth()) {
            joinChatRoomConfirmView.f130588h.setOrientation(1);
        } else {
            joinChatRoomConfirmView.f130588h.setOrientation(0);
        }
        if (view != null) {
            joinChatRoomConfirmView.f130588h.addView(view);
        }
        if (view2 != null) {
            joinChatRoomConfirmView.f130588h.addView(view2);
        }
    }
}
