package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f144247d;

    public h0(i0 i0Var) {
        this.f144247d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.MemoryWatchDog", "after backgroundTrim: %s", this.f144247d.f144257d.g());
    }
}
