package cg1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class u0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f23632d;

    public u0(v0 v0Var) {
        this.f23632d = v0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupMoveRecoverUI", "user click close. stop recover merge, backupState[%d].", Integer.valueOf(this.f23632d.f23634d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 48L, 1L, false);
        bg1.d.i().h().e();
        bg1.d.i().j().e(true, true, -100);
    }
}
