package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.repairer.config.roambackup.RepairerConfigEnableRoamBackup;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v0 f87493d = new v0();

    public v0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iC = qy1.d.g().c(new RepairerConfigEnableRoamBackup());
        m2.j("RoamBackupExpt", "Exp value of clicfg_unify_enable_new_roam_backup is " + iC, null);
        return Boolean.valueOf(iC == 1);
    }
}
