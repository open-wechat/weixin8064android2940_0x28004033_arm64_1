package com.tencent.mm.ui.conversation;

import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
public class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainUI f195271d;

    public w6(MainUI mainUI) {
        this.f195271d = mainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f195271d.f194441w;
        qVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "destroyBanner", null);
        qVar.f195106s = true;
        qVar.c();
        qVar.a(qVar.f195094d);
        qVar.a(qVar.f195095e);
        qVar.a(qVar.f195096f);
        qVar.a(qVar.f195097g);
        com.tencent.mm.network.s0 s0Var = qVar.f195099i;
        rg0.j1.i();
        rg0.j1.n().d(s0Var);
        IListener iListener = qVar.f195100m;
        if (iListener != null) {
            iListener.dead();
        }
        IListener iListener2 = qVar.f195101n;
        if (iListener2 != null) {
            iListener2.dead();
        }
        if (rg0.j1.a()) {
            nt0.n8.b().H(qVar);
        }
        qVar.f195102o = null;
    }
}
