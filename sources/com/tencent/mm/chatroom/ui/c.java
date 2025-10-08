package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c implements r53.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatRoomBindAppUI f61158a;

    public c(ChatRoomBindAppUI chatRoomBindAppUI) {
        this.f61158a = chatRoomBindAppUI;
    }

    @Override // r53.v2
    public final void a(boolean z16, String str, String str2) {
        if (z16) {
            tw4.u7.h(this.f61158a.getContext(), this.f61158a.getContext().getString(R.string.f46803ay3));
            Intent intent = new Intent();
            intent.putExtra("key_chat_room_open_id", str2);
            rd5.u0 u0Var = rd5.t0.f344539d;
            b bVar = new b(this.f61158a, intent);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(bVar, 500L, false);
        }
    }
}
