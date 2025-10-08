package gg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import nt0.n8;

/* loaded from: classes14.dex */
public class k0 implements DialogInterface.OnClickListener {
    public k0(BackupPcUI backupPcUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupPcUI", "closeImpl merging user click close. stop recover merge.", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 26L, 1L, false);
        n8.b().q().x(y2.USERINFO_BACKUP_PC_MERGERING_BOOLEAN, Boolean.FALSE);
        fg1.c.i().h().e();
        fg1.c.i().k().b(true, true, -100);
    }
}
