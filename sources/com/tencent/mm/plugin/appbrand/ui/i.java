package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.modelgeo.Addr;

/* loaded from: classes10.dex */
public class i implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ j f84546a;

    public i(j jVar) {
        this.f84546a = jVar;
    }

    @Override // o20.e
    public void onLocationAddr(Addr addr) {
        j jVar = this.f84546a;
        jVar.f84568d.f84073q = addr.f66774e + " " + addr.f66775f;
        com.tencent.mm.sdk.platformtools.r4.H("MicroMsg.AppBrandAuthorizeDetailUI").putString("KEY_ADDRESS", jVar.f84568d.f84073q);
        jVar.f84568d.M6();
    }
}
