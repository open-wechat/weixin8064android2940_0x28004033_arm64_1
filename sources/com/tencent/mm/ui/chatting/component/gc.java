package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class gc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hc f187431d;

    public gc(hc hcVar) {
        this.f187431d = hcVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zD = nt0.n8.b().n().d(pt0.c.Chatting);
        hc hcVar = this.f187431d;
        if (zD) {
            hcVar.f187502a.k0();
        } else {
            hcVar.f187502a.s0();
        }
    }
}
