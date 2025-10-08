package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final a2 f87145d = new a2();

    @Override // java.lang.Runnable
    public final void run() {
        if (rg0.j1.a()) {
            m2.j("MM.RoamBackup.RoamServiceInitializer", "Clean backup Download & Upload Dir", null);
            u1 u1Var = u1.f87319a;
            u1Var.b(u1.f87323e);
            u1Var.b(u1.f87322d);
        }
    }
}
