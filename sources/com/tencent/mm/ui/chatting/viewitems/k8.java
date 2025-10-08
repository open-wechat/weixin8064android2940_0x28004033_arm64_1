package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes.dex */
public final class k8 implements j11.z0 {
    @Override // j11.z0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderOrder", "miniprogram died!", null);
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderOrder", "enter miniprogram error!", null);
    }

    @Override // j11.z0
    public void c(String str) {
    }

    @Override // j11.z0
    public void d() {
    }

    @Override // j11.z0
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderOrder", "exit miniprogram!", null);
    }
}
