package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.ClearCacheEvent;

/* loaded from: classes11.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f195730d;

    public i2(ClearCacheUI clearCacheUI, long j16) {
        this.f195730d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f195730d;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ClearCacheUI", "doClearCache flag %d", Long.valueOf(j16));
        if ((1 & j16) != 0) {
            com.tencent.mm.vfs.w6.f(au.a.a());
        }
        if ((2 & j16) != 0) {
            com.tencent.mm.vfs.w6.f(bv0.b.f18227a);
        }
        if ((4 & j16) != 0) {
            com.tencent.mm.vfs.w6.f(vj0.b.h0());
        }
        if ((8 & j16) != 0) {
            nt0.n8.b().getClass();
            com.tencent.mm.vfs.w6.f(((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).aa());
        }
        if ((16 & j16) != 0) {
            com.tencent.mm.vfs.w6.f(wf1.x.a());
        }
        if ((32 & j16) != 0) {
            nt0.n8.b().getClass();
            com.tencent.mm.vfs.w6.f(com.tencent.mm.storage.w2.a());
        }
        if ((j16 & 64) != 0) {
            nt0.n8.b();
            com.tencent.mm.vfs.w6.f(((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).aa());
        }
        ClearCacheEvent clearCacheEvent = new ClearCacheEvent();
        clearCacheEvent.f51410g.getClass();
        clearCacheEvent.e();
        com.tencent.mm.sdk.platformtools.x3.h(new h2(this));
    }
}
