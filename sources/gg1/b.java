package gg1;

import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;

/* loaded from: classes14.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246815d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f246816e;

    public b(BackupMigratePCUI backupMigratePCUI, Runnable runnable) {
        this.f246815d = backupMigratePCUI;
        this.f246816e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BackupMigratePCUI backupMigratePCUI = this.f246815d;
        if (!backupMigratePCUI.f87042h) {
            Runnable runnable = this.f246816e;
            runnable.run();
            backupMigratePCUI.f87046o.postDelayed(new b(backupMigratePCUI, runnable), 400L);
            return;
        }
        hl.d dVar = backupMigratePCUI.f87040f;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar.n().setEnabled(true);
        hl.d dVar2 = backupMigratePCUI.f87040f;
        if (dVar2 != null) {
            dVar2.c().setEnabled(true);
        } else {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
    }
}
