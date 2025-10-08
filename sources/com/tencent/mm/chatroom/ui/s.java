package com.tencent.mm.chatroom.ui;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes7.dex */
public class s extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61505a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ChatroomInfoUI chatroomInfoUI, Looper looper) {
        super(looper);
        this.f61505a = chatroomInfoUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        boolean z16 = ChatroomInfoUI.Y;
        ChatroomInfoUI chatroomInfoUI = this.f61505a;
        chatroomInfoUI.r7();
        String strR0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().R0(chatroomInfoUI.B);
        String str = chatroomInfoUI.R;
        if (str == null || str.equals(strR0)) {
            return;
        }
        chatroomInfoUI.i1();
    }
}
