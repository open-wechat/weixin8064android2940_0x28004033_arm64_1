package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61267d;

    public h0(ChatroomInfoUI chatroomInfoUI) {
        this.f61267d = chatroomInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatroomInfoUI chatroomInfoUI = this.f61267d;
        tw4.u7.h(chatroomInfoUI.getContext(), chatroomInfoUI.getResources().getString(R.string.hqj));
        Intent intent = new Intent();
        intent.putExtra("dismiss_chatroom", true);
        chatroomInfoUI.setResult(-1, intent);
        if (chatroomInfoUI.isFinishing()) {
            return;
        }
        chatroomInfoUI.finish();
    }
}
