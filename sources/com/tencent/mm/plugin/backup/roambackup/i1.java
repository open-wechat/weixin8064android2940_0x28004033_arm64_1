package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f87200d;

    public i1(o1 o1Var) {
        this.f87200d = o1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o1 o1Var = this.f87200d;
        m2.j(o1Var.f87245d, "downgrade", null);
        o1Var.fa();
    }
}
