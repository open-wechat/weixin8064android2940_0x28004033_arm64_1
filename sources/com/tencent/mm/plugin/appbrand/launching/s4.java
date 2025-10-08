package com.tencent.mm.plugin.appbrand.launching;

import android.util.Pair;

/* loaded from: classes8.dex */
public class s4 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f80283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f80284e;

    public s4(x4 x4Var, String str) {
        this.f80284e = x4Var;
        this.f80283d = str;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f80283d;
    }

    @Override // java.lang.Runnable
    public void run() {
        x4 x4Var = this.f80284e;
        x4Var.getClass();
        q11.b bVar = (q11.b) com.tencent.mm.plugin.appbrand.app.h9.Ma(q11.b.class);
        String str = x4Var.f80487a;
        int i16 = x4Var.f80493g.f73023d;
        int i17 = x4Var.f80490d;
        Pair pairX0 = bVar.x0(gl.d4.COL_USERNAME, str, 1, i17);
        if (((Boolean) pairX0.first).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "sync blocked with username(%s) scene(%d)", str, Integer.valueOf(i17));
            o11.f.INSTANCE.b(((Integer) pairX0.second).intValue(), 164);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.ContactSilentSyncProcess", "[appversion] start() username %s, scene %d", str, Integer.valueOf(i17));
        long jCurrentTimeMillis = System.currentTimeMillis();
        t4 t4Var = new t4(x4Var);
        com.tencent.mm.plugin.appbrand.config.p.j(x4Var.f80487a, true, new v4(x4Var, str, i16, jCurrentTimeMillis), t4Var);
    }
}
