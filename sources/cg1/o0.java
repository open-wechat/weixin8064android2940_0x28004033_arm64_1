package cg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f23623d;

    public o0(y0 y0Var) {
        this.f23623d = y0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveRecoverUI", "move phone old version", null);
        BackupMoveRecoverUI backupMoveRecoverUI = this.f23623d.f23641d;
        boolean z16 = BackupMoveRecoverUI.f87014r;
        backupMoveRecoverUI.N6(1);
    }
}
