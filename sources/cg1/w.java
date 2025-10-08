package cg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveQRCodeUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class w implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMoveQRCodeUI f23636d;

    public w(BackupMoveQRCodeUI backupMoveQRCodeUI) {
        this.f23636d = backupMoveQRCodeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveQRCodeUI", "user click close. stop move.", null);
        bg1.d.i().h().e();
        bg1.d.i().k().e(true);
        bg1.d.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        int i17 = BackupMoveQRCodeUI.f87008n;
        this.f23636d.N6(1);
    }
}
