package com.tencent.mm.plugin.fav;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import es2.z;

/* loaded from: classes9.dex */
public class k extends fs2.c {
    public k(o oVar) {
    }

    @Override // fs2.c
    public String getName() {
        return "InitFTSFavPluginTask";
    }

    @Override // fs2.c
    public boolean i() {
        b02.a aVar = new b02.a();
        ((d0) ((z) n0.c(z.class))).cb(aVar);
        aVar.create();
        b02.i iVar = new b02.i();
        ((d0) ((z) n0.c(z.class))).hb(6, iVar);
        iVar.f();
        return true;
    }
}
