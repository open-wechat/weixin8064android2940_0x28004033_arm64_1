package com.tencent.mm.ui.conversation;

import android.view.View;

/* loaded from: classes7.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n2 f195210d;

    /* renamed from: e */
    public final /* synthetic */ int f195211e;

    /* renamed from: f */
    public final /* synthetic */ int f195212f;

    public t0(u0 u0Var, n2 n2Var, int i16, int i17) {
        this.f195210d = n2Var;
        this.f195211e = i16;
        this.f195212f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        n2 n2Var = this.f195210d;
        Object parent = n2Var.f194986c.getParent();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "expected nicknameParent width: %d, nicknameParent width:%d, expected nickname width: %d, nickname width:%d", Integer.valueOf(this.f195211e), Integer.valueOf(parent instanceof View ? ((View) parent).getWidth() : 0), Integer.valueOf(this.f195212f), Integer.valueOf(n2Var.f194986c.getWidth()));
    }
}
