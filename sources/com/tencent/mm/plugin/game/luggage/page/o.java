package com.tencent.mm.plugin.game.luggage.page;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f131508d;

    /* renamed from: e */
    public final /* synthetic */ p f131509e;

    public o(p pVar, boolean z16) {
        this.f131509e = pVar;
        this.f131508d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f131508d;
        p pVar = this.f131509e;
        if (z16) {
            pVar.f131511a.K.setVisibility(0);
        } else {
            pVar.f131511a.K.setVisibility(8);
        }
    }
}
