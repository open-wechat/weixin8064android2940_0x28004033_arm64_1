package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigEnableRoamBackup;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes7.dex */
public final class s0 extends bv4.w implements tt.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j("RoamBackupExpt", "Exp value of clicfg_unify_enable_new_roam_backup is " + qy1.d.g().c(new RepairerConfigEnableRoamBackup()), null);
        i2 i2Var = i2.f87201a;
        i2Var.a();
        i2Var.b();
        q0.f87256a.b(new r0(this));
    }
}
