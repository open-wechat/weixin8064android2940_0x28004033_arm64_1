package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jh1.j0 f87194d;

    public h0(jh1.j0 j0Var) {
        this.f87194d = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("Try remove invalid task by pkgId=");
        jh1.j0 j0Var = this.f87194d;
        sb6.append(j0Var.a());
        m2.j("MicroMsg.NewRoamBackupManager", sb6.toString(), null);
        jh1.i1.f279987a.e(j0Var.a(), false);
    }
}
