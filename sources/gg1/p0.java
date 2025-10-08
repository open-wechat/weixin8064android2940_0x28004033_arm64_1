package gg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f246856d;

    public p0(q0 q0Var) {
        this.f246856d = q0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupPcUI", "user click close. stop backup.", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 10L, 1L, false);
        fg1.c.i().l().d(13737, 4);
        fg1.c.i().h().e();
        fg1.c.i().l().e(true);
        fg1.c.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        BackupPcUI backupPcUI = this.f246856d.f246858d.f246846d;
        boolean z17 = BackupPcUI.f87047p;
        backupPcUI.N6(1);
    }
}
