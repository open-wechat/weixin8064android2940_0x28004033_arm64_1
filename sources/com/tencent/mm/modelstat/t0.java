package com.tencent.mm.modelstat;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class t0 implements xu4.b0 {
    public t0(w0 w0Var) {
    }

    @Override // xu4.b0
    public void e() {
    }

    @Override // xu4.b0
    public void s() {
        d0 d0VarDa;
        j1.i();
        if (!j1.a() || (d0VarDa = w0.da()) == null) {
            return;
        }
        m2.j("MicroMsg.SubCoreStat", "summer preCloseCallback netStatStg: " + d0VarDa, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d0VarDa.f67354f.a(true);
        m2.j("MicroMsg.NetStat", "summer net appendAllToDisk end takes: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null);
    }

    @Override // xu4.b0
    public void w() {
    }
}
