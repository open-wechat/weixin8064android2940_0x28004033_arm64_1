package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class qc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb f188008d;

    public qc(tb tbVar) {
        this.f188008d = tbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iC = nt0.e2.c(1);
        ((rd5.t0) rd5.t0.f344539d).B(new pc(this, iC));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.HeaderComponent", "updateTitleUnread  last time %d, unread %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(iC));
    }
}
