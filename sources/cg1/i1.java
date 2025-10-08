package cg1;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes9.dex */
public class i1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f23605d;

    /* renamed from: e */
    public final /* synthetic */ j1 f23606e;

    public i1(j1 j1Var, int i16) {
        this.f23606e = j1Var;
        this.f23605d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupUI", "low battery, user click sure. battery:%d", Integer.valueOf(this.f23605d));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(485L, 21L, 1L, false);
        g0Var.c(11788, 3);
        j1 j1Var = this.f23606e;
        MMWizardActivity.O6(j1Var.f23611d, new Intent(j1Var.f23611d, (Class<?>) BackupMoveChooseUI.class));
    }
}
