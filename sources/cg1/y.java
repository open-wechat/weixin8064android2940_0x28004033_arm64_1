package cg1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class y implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f23640d;

    public y(z zVar) {
        this.f23640d = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveRecoverUI", "user click close. stop recover merge, backupState[%d].", Integer.valueOf(this.f23640d.f23642d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 48L, 1L, false);
        bg1.d.i().h().e();
        bg1.d.i().j().e(true, true, -100);
    }
}
