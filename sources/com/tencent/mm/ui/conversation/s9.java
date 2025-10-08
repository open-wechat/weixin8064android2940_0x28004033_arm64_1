package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class s9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f195203d;

    public s9(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f195203d = openImKefuServiceConversationFmUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "clearKefuServiceConversationUnReadCount", null);
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).d0(this.f195203d.f194479d);
    }
}
