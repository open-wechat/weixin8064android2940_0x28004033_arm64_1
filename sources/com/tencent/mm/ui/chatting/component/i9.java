package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.ui.chatting.ChattingUIFragment;

/* loaded from: classes7.dex */
public class i9 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k9 f187539a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(k9 k9Var, Looper looper) {
        super(looper);
        this.f187539a = k9Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        k9 k9Var = this.f187539a;
        k9Var.f186947d.Y();
        int i16 = message.what;
        if (i16 == 1) {
            boolean z16 = ((tg) ((hx4.l1) k9Var.f186947d.f315255c.a(hx4.l1.class))).f188144g;
            ((ChattingUIFragment) k9Var.f186947d.f315266n).N0(false);
            ((ChattingUIFragment) k9Var.f186947d.f315266n).M0(true);
            if (z16) {
                ((ChattingUIFragment) k9Var.f186947d.f315266n).A.c(true);
            } else {
                Bundle bundle = new Bundle();
                bundle.putBoolean("load_bottom", true);
                ((ChattingUIFragment) k9Var.f186947d.f315266n).F0(bundle);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$handleMessage] load bottom! isFromSearch:%s talker:%s", Boolean.valueOf(z16), k9Var.f186947d.v());
            return;
        }
        if (i16 == 2) {
            ((ChattingUIFragment) k9Var.f186947d.f315266n).N0(true);
            ((ChattingUIFragment) k9Var.f186947d.f315266n).M0(true);
            k9Var.f187656h.postDelayed(new h9(this), 300L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$handleMessage] unLoad bottom! talker:%s", k9Var.f186947d.v());
            return;
        }
        if (i16 != 4) {
            if (i16 == 8) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$handleMessage] reset presenter", null);
                k9Var.f186947d.f315264l.v0();
                return;
            }
            return;
        }
        ((ChattingUIFragment) k9Var.f186947d.f315266n).N0(false);
        ((ChattingUIFragment) k9Var.f186947d.f315266n).M0(true);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("load_bottom", true);
        ((ChattingUIFragment) k9Var.f186947d.f315266n).F0(bundle2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$handleMessage] unLoad bottom and reset! talker:%s", k9Var.f186947d.v());
    }
}
