package com.tencent.mm.plugin.game.model.silent_download;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x3;
import ds.i0;

/* loaded from: classes9.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f132037d;

    /* renamed from: e */
    public final /* synthetic */ c0 f132038e;

    public z(c0 c0Var, n nVar) {
        this.f132038e = c0Var;
        this.f132037d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i0 i0Var = (i0) n0.c(i0.class);
        String str = this.f132037d.field_appId;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.j(str, false);
        x3.h(new y(this));
    }
}
