package cg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f23561d;

    public a1(BackupMoveRecoverUI backupMoveRecoverUI, int i16) {
        this.f23561d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveRecoverUI", "user click close. stop recover move, backupState[%d].", Integer.valueOf(this.f23561d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 44L, 1L, false);
        bg1.d.i().j().c(11789, 5);
        bg1.d.i().h().e();
        bg1.d.i().j().e(true, true, -100);
    }
}
