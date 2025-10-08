package cg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class g1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMoveUI f23598d;

    public g1(BackupMoveUI backupMoveUI) {
        this.f23598d = backupMoveUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveUI", "user click close. stop move.", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 25L, 1L, false);
        bg1.d.i().h().e();
        bg1.d.i().k().e(false);
        bg1.d.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        int i17 = BackupMoveUI.f87025p;
        this.f23598d.N6(1);
    }
}
