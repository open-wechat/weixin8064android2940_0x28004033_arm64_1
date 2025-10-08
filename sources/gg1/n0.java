package gg1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class n0 implements DialogInterface.OnClickListener {
    public n0(o0 o0Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupPcUI", "user click close. stop recover.", null);
        fg1.c.i().h().e();
        fg1.c.i().k().b(true, true, -100);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 52L, 1L, false);
        fg1.c.i().k().a(13737, 4);
    }
}
