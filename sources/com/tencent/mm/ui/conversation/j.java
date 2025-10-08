package com.tencent.mm.ui.conversation;

import android.view.View;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n2 f194872d;

    /* renamed from: e */
    public final /* synthetic */ int f194873e;

    /* renamed from: f */
    public final /* synthetic */ int f194874f;

    public j(k kVar, n2 n2Var, int i16, int i17) {
        this.f194872d = n2Var;
        this.f194873e = i16;
        this.f194874f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        n2 n2Var = this.f194872d;
        Object parent = n2Var.f194986c.getParent();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "expected nicknameParent width: %d, nicknameParent width:%d, expected nickname width: %d, nickname width:%d", Integer.valueOf(this.f194873e), Integer.valueOf(parent instanceof View ? ((View) parent).getWidth() : 0), Integer.valueOf(this.f194874f), Integer.valueOf(n2Var.f194986c.getWidth()));
    }
}
