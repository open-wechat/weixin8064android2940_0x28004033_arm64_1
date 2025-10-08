package gg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class l0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f246849d;

    public l0(m0 m0Var) {
        this.f246849d = m0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupPcUI", "user click close. stop backup.", null);
        fg1.c.i().h().e();
        fg1.c.i().l().e(true);
        fg1.c.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 52L, 1L, false);
        fg1.c.i().l().d(13737, 4);
        BackupPcUI backupPcUI = this.f246849d.f246851d.f246846d;
        boolean z17 = BackupPcUI.f87047p;
        backupPcUI.N6(1);
    }
}
