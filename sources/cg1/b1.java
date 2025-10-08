package cg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import nt0.n8;

/* loaded from: classes14.dex */
public class b1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f23563d;

    /* renamed from: e */
    public final /* synthetic */ BackupMoveRecoverUI f23564e;

    public b1(BackupMoveRecoverUI backupMoveRecoverUI, int i16) {
        this.f23564e = backupMoveRecoverUI;
        this.f23563d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveRecoverUI", "user click close. stop recover merge, backupState[%d]", Integer.valueOf(this.f23563d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 48L, 1L, false);
        n8.b().q().x(y2.USERINFO_BACKUP_MOVE_MERGERING_BOOLEAN, Boolean.FALSE);
        bg1.d.i().h().e();
        bg1.d.i().j().e(true, true, -100);
        boolean z16 = BackupMoveRecoverUI.f87014r;
        this.f23564e.N6(1);
    }
}
