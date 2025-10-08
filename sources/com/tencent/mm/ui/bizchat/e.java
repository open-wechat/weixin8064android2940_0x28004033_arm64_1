package com.tencent.mm.ui.bizchat;

import bu0.x2;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import nt0.n8;
import nt0.n9;

/* loaded from: classes7.dex */
public class e implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f186368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186369e;

    public e(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI, long j16) {
        this.f186369e = bizChatConversationFmUI;
        this.f186368d = j16;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f186369e.f186316q;
    }

    @Override // nt0.n9
    public void c() {
        BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI = this.f186369e;
        if (bizChatConversationFmUI.f186309g != null) {
            cu0.m mVarYa = x2.ya();
            long j16 = this.f186368d;
            mVarYa.x0(j16);
            x2.Fa().O0(j16);
            if (x2.Fa().d1(bizChatConversationFmUI.f186312m) <= 0) {
                ((q3) n8.b().s()).k(bizChatConversationFmUI.f186312m);
            }
            bizChatConversationFmUI.f186309g.dismiss();
        }
    }
}
