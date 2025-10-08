package com.tencent.mm.chatroom.ui;

import android.content.Intent;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatRoomBindAppUI f61107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f61108e;

    public b(ChatRoomBindAppUI chatRoomBindAppUI, Intent intent) {
        this.f61107d = chatRoomBindAppUI;
        this.f61108e = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChatRoomBindAppUI chatRoomBindAppUI = this.f61107d;
        chatRoomBindAppUI.setResult(-1, this.f61108e);
        chatRoomBindAppUI.finish();
    }
}
