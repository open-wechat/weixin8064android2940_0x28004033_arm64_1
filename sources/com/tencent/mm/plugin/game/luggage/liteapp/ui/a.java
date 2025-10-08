package com.tencent.mm.plugin.game.luggage.liteapp.ui;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f131399d;

    /* renamed from: e */
    public final /* synthetic */ b f131400e;

    public a(b bVar, boolean z16) {
        this.f131400e = bVar;
        this.f131399d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f131399d;
        b bVar = this.f131400e;
        if (z16) {
            bVar.f131401a.C.setVisibility(0);
        } else {
            bVar.f131401a.C.setVisibility(8);
        }
    }
}
