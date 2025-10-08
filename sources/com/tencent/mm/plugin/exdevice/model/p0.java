package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.y7;

/* loaded from: classes.dex */
public class p0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f93495a;

    public p0(long j16, Runnable runnable) {
        this.f93495a = runnable;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceLogic", "getContact failed", null);
            return;
        }
        boolean z17 = x8.f182599a;
        System.currentTimeMillis();
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        com.tencent.mm.modelavatar.g.f(str, 3);
        Runnable runnable = this.f93495a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
