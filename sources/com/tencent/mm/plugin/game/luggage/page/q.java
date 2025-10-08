package com.tencent.mm.plugin.game.luggage.page;

import android.view.View;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f131513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f131514e;

    public q(u uVar, boolean z16) {
        this.f131514e = uVar;
        this.f131513d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f131513d) {
            this.f131514e.k();
            return;
        }
        u uVar = this.f131514e;
        synchronized (uVar) {
            View view = uVar.I;
            if (view != null && view.getParent() != null) {
                uVar.f172668o.removeView(uVar.I);
            }
            uVar.I = null;
            ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
            ts1.u uVar2 = uVar.L;
            ((ss1.q) sVar).getClass();
            LinkedList linkedList = com.tencent.mm.plugin.downloader_app.model.k0.f91919v;
            com.tencent.mm.plugin.downloader_app.model.i0.f91916a.getClass();
            com.tencent.mm.plugin.downloader_app.model.k0.f91919v.remove(uVar2);
        }
    }
}
