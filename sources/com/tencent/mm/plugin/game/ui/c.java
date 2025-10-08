package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class c implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ d f132631d;

    public c(d dVar) {
        this.f132631d = dVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        d dVar = this.f132631d;
        dVar.f132915g.d();
        com.tencent.mm.sdk.platformtools.e4 e4Var = dVar.f132915g;
        int i16 = d.f132911i;
        long j16 = 500;
        e4Var.c(j16, j16);
    }
}
