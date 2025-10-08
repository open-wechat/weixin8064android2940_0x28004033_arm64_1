package cg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveQRCodeUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f23622d;

    public o(u uVar) {
        this.f23622d = uVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveQRCodeUI", "CLIENT_NOT_SUPPORT_SELECT_TIME_AND_QUICK_BACKUP, user click cancel.", null);
        BackupMoveQRCodeUI.Q6(this.f23622d.f23631d);
    }
}
