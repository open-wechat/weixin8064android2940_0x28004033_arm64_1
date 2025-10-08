package cg1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.b0$$b;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import com.tencent.mm.plugin.backup.backupmoveui.BackupUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes14.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupUI f23611d;

    public j1(BackupUI backupUI) {
        this.f23611d = backupUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupUI backupUI = this.f23611d;
        if (!b.a(backupUI.getContext(), new b0$$b())) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        r2 r2VarQ = n8.b().q();
        y2 y2Var = y2.USERINFO_BACKUP_MOVE_RECOVERING_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) r2VarQ.m(y2Var, bool)).booleanValue()) {
            zf1.g gVarE = bg1.d.i().e();
            gVarE.getClass();
            boolean z16 = x8.f182599a;
            if (gVarE.f444539a != -100) {
                Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
                className.addFlags(335544320);
                className.putExtra("nofification_type", "backup_move_notification");
                Context context = a3.f181960a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(className);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            n8.b().q().x(y2Var, bool);
        }
        r2 r2VarQ2 = n8.b().q();
        y2 y2Var2 = y2.USERINFO_BACKUP_PC_BACKUPING_BOOLEAN;
        if (((Boolean) r2VarQ2.m(y2Var2, bool)).booleanValue() || ((Boolean) n8.b().q().m(y2.USERINFO_BACKUP_PC_RECOVERING_BOOLEAN, bool)).booleanValue()) {
            zf1.g gVarE2 = fg1.c.i().e();
            gVarE2.getClass();
            boolean z17 = x8.f182599a;
            if (gVarE2.f444539a != -100) {
                Intent className2 = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
                className2.addFlags(335544320);
                className2.putExtra("nofification_type", "back_to_pcmgr_notification");
                Context context2 = a3.f181960a;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(className2);
                Collections.reverse(arrayList3);
                ie0.a.d(context2, arrayList3.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            n8.b().q().x(y2Var2, bool);
            n8.b().q().x(y2.USERINFO_BACKUP_PC_RECOVERING_BOOLEAN, bool);
        }
        int iD = zf1.l.d();
        if (iD < 20) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(485L, 7L, 1L, false);
            g0Var.c(11787, 4);
            tw4.e1.l(this.f23611d, R.string.a88, R.string.a87, R.string.acg, R.string.f46643a72, false, new i1(this, iD), null, R.color.f35537ej);
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(485L, 21L, 1L, false);
            g0Var2.c(11788, 3);
            MMWizardActivity.O6(backupUI, new Intent(backupUI, (Class<?>) BackupMoveChooseUI.class));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
