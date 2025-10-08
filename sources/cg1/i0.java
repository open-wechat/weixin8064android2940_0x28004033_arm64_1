package cg1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class i0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f23604d;

    public i0(j0 j0Var) {
        this.f23604d = j0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveRecoverUI", "user click close. stop recover, backupState[%d].", Integer.valueOf(this.f23604d.f23609d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 44L, 1L, false);
        bg1.d.i().j().c(11789, 5);
        bg1.d.i().h().e();
        bg1.d.i().j().e(true, true, -100);
    }
}
