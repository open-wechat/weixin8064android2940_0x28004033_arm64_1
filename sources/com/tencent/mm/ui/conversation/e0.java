package com.tencent.mm.ui.conversation;

import android.content.Intent;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public int f194748d = 0;

    /* renamed from: e */
    public int f194749e;

    /* renamed from: f */
    public int f194750f;

    /* renamed from: g */
    public Intent f194751g;

    /* renamed from: h */
    public final /* synthetic */ BaseConversationUI f194752h;

    public e0(BaseConversationUI baseConversationUI, r rVar) {
        this.f194752h = baseConversationUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseConversationUI", "on post select image job, acc has ready, retry count %d", Integer.valueOf(this.f194748d));
            BaseConversationUI baseConversationUI = this.f194752h;
            baseConversationUI.startChatting(baseConversationUI.lastRestoreTalker);
            com.tencent.mm.sdk.platformtools.x3.h(new d0(this));
            return;
        }
        int i16 = this.f194748d;
        if (i16 >= 3) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseConversationUI", "on post select image job, match max retry count", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseConversationUI", "on post select image job, acc not ready, cur retry count %d", Integer.valueOf(i16));
        this.f194748d++;
        com.tencent.mm.sdk.platformtools.x3.i(this, 300L);
    }

    public String toString() {
        return super.toString() + "|PostSelectImageJob";
    }
}
