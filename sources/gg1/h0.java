package gg1;

import android.content.res.Resources;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246839d;

    public h0(BackupMigratePCUI backupMigratePCUI) {
        this.f246839d = backupMigratePCUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        a aVar = BackupMigratePCUI.f87039p;
        BackupMigratePCUI backupMigratePCUI = this.f246839d;
        zf1.g gVarT6 = backupMigratePCUI.T6();
        boolean z16 = x8.f182599a;
        if (1 == gVarT6.f444539a || 12 == backupMigratePCUI.T6().f444539a) {
            backupMigratePCUI.k7(-1);
        }
    }
}
