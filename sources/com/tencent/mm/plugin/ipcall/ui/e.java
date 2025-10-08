package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes10.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f134312d;

    public e(o oVar) {
        this.f134312d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        o oVar = this.f134312d;
        if (jCurrentTimeMillis - oVar.f134490q < 500) {
            com.tencent.mm.sdk.platformtools.x3.h(new d(this));
            return;
        }
        oVar.f134487n = cz2.c.e(oVar.f134482i, oVar.f134485l + oVar.f134486m);
        com.tencent.mm.sdk.platformtools.x3.h(new c(this, com.tencent.mm.plugin.ipcall.model.r.aa().O0(oVar.f134487n)));
    }
}
