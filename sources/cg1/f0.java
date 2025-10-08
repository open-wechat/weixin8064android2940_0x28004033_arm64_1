package cg1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class f0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f23593d;

    public f0(g0 g0Var) {
        this.f23593d = g0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveRecoverUI", "user click close. stop recover, backupState[%d].", Integer.valueOf(this.f23593d.f23596d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 44L, 1L, false);
        bg1.d.i().j().c(11789, 6);
        bg1.d.i().h().e();
        bg1.d.i().j().e(true, true, -100);
    }
}
