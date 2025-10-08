package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189540d;

    public y1(w1 w1Var, com.tencent.mm.storage.i8 i8Var) {
        this.f189540d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.i8 i8Var = this.f189540d;
        i8Var.f253141J = 0;
        i8Var.f253154r = true;
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "msg.setNotClean msgId = " + i8Var.getMsgId(), null);
    }
}
