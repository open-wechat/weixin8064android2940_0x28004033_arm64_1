package gg1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;

/* loaded from: classes14.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.f0 f246821d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f246822e;

    /* renamed from: f */
    public final /* synthetic */ BackupMigratePCUI f246823f;

    public c0(kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var, BackupMigratePCUI backupMigratePCUI) {
        this.f246821d = f0Var;
        this.f246822e = h0Var;
        this.f246823f = backupMigratePCUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.f0 f0Var = this.f246821d;
        int i16 = f0Var.f292775d;
        if (i16 < 3) {
            f0Var.f292775d = i16 + 1;
        } else {
            f0Var.f292775d = 1;
        }
        int i17 = f0Var.f292775d;
        kotlin.jvm.internal.h0 h0Var = this.f246822e;
        if (i17 == 1) {
            h0Var.f292782d = ".  ";
        } else if (i17 == 2) {
            h0Var.f292782d = ".. ";
        } else if (i17 == 3) {
            h0Var.f292782d = "...";
        }
        StringBuilder sb6 = new StringBuilder();
        BackupMigratePCUI backupMigratePCUI = this.f246823f;
        sb6.append(backupMigratePCUI.getString(R.string.a71));
        sb6.append((String) h0Var.f292782d);
        backupMigratePCUI.m7(R.string.aci, sb6.toString());
        hl.d dVar = backupMigratePCUI.f87040f;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar.n().setEnabled(false);
        hl.d dVar2 = backupMigratePCUI.f87040f;
        if (dVar2 != null) {
            dVar2.c().setEnabled(false);
        } else {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
    }
}
