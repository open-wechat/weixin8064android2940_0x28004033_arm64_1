package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f140764d;

    public e3(i4 i4Var) {
        this.f140764d = i4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140764d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danial mSelfReleaseRunnable mCurrentStatus%d mIsJoiningRoom %b", Integer.valueOf(i4Var.f140832n), Boolean.valueOf(i4Var.S));
        if (i4Var.f140832n != 0 || i4Var.S) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: still not join room in %d ms. directly release", 180000L);
        i4.m(i4Var, true);
    }
}
