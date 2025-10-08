package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f87195d;

    public h1(o1 o1Var) {
        this.f87195d = o1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o1 o1Var = this.f87195d;
        m2.j(o1Var.f87245d, "cancelDowngrade", null);
        o1Var.da();
    }
}
