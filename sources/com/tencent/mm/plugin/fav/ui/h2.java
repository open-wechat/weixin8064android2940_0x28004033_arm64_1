package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class h2 implements nb {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i2 f95489a;

    public h2(i2 i2Var) {
        this.f95489a = i2Var;
    }

    @Override // com.tencent.mm.plugin.fav.ui.nb
    public void a() {
        i2 i2Var = this.f95489a;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = i2Var.f95510f.f95525a.f94792p;
        if (cVar != null) {
            cVar.c();
            com.tencent.mm.sdk.platformtools.x3.h(new g2(this));
            i2Var.f95510f.f95525a.Q6(6, 0, false);
        }
    }
}
