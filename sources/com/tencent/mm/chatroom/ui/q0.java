package com.tencent.mm.chatroom.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f61465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61466e;

    public q0(ChatroomInfoUI chatroomInfoUI, int i16) {
        this.f61466e = chatroomInfoUI;
        this.f61465d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatroomInfoUI chatroomInfoUI = this.f61466e;
        View viewX = ((com.tencent.mm.ui.base.preference.b) chatroomInfoUI.f60767i).x(this.f61465d, chatroomInfoUI.getListView());
        if (viewX != null) {
            h15.a.a(chatroomInfoUI.getContext(), viewX);
        }
    }
}
