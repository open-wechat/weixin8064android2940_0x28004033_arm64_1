package com.tencent.mm.plugin.backup.backupui;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.g2;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.backupui.BackupChooseBackupModeUI;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.plugin.setting.ui.setting.b;
import com.tencent.mm.plugin.setting.ui.setting.g;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigEnableRoamBackup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import jg1.f;
import qy1.d;
import sg1.s1;
import tt.v;
import tt.x;
import ur.a;

/* loaded from: classes7.dex */
public class BackupChooseBackupModeUI extends MMWizardActivity {

    /* renamed from: g */
    public static final /* synthetic */ int f87055g = 0;

    /* renamed from: f */
    public final b f87056f = new f(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.jb;
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.ach);
        if (((s1) ((v) n0.c(v.class))).da()) {
            setMMTitle(R.string.mnw);
            ((TextView) findViewById(R.id.tgy)).setText(R.string.o08);
            ((TextView) findViewById(R.id.tgx)).setText(R.string.o07);
        }
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: jg1.e$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = BackupChooseBackupModeUI.f87055g;
                this.f279794d.finish();
                return true;
            }
        });
        ((a) ((g2) n0.c(g2.class))).da();
        int iC = d.g().c(new RepairerConfigEnableRoamBackup());
        m2.j("RoamBackupExpt", "Exp value of clicfg_unify_enable_new_roam_backup is " + iC, null);
        final boolean z16 = iC == 1;
        if (z16) {
            m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87503f, null);
            RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
            roamBackupRecoverReport28098Struct.f57142d = 1L;
            roamBackupRecoverReport28098Struct.f57143e = 1L;
            roamBackupRecoverReport28098Struct.k();
        }
        findViewById(R.id.abq).setOnClickListener(new View.OnClickListener() { // from class: jg1.e$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = BackupChooseBackupModeUI.f87055g;
                BackupChooseBackupModeUI backupChooseBackupModeUI = this.f279795d;
                backupChooseBackupModeUI.getClass();
                ArrayList arrayList = new ArrayList();
                boolean z17 = z16;
                arrayList.add(Boolean.valueOf(z17));
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", backupChooseBackupModeUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Boolean.valueOf(z17));
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", backupChooseBackupModeUI, array2);
                if (z17) {
                    m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.f87505h, null);
                    RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct2 = new RoamBackupRecoverReport28098Struct();
                    roamBackupRecoverReport28098Struct2.f57142d = 1L;
                    roamBackupRecoverReport28098Struct2.f57143e = 3L;
                    roamBackupRecoverReport28098Struct2.k();
                }
                if (fg1.c.n(backupChooseBackupModeUI, R.string.ack)) {
                    ie0.a.h(backupChooseBackupModeUI, "com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(backupChooseBackupModeUI, "com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                } else {
                    ((o1) ((x) n0.c(x.class))).Ba(backupChooseBackupModeUI);
                    ie0.a.h(backupChooseBackupModeUI, "com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(backupChooseBackupModeUI, "com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            }
        });
        findViewById(R.id.abr).setOnClickListener(new View.OnClickListener() { // from class: jg1.e$$c
            /* JADX WARN: Removed duplicated region for block: B:31:0x00fe  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onClick(android.view.View r9) throws java.lang.IllegalAccessException {
                /*
                    Method dump skipped, instructions count: 284
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: jg1.e$$c.onClick(android.view.View):void");
            }
        });
        if (z16) {
            ((TextView) findViewById(R.id.rcq)).setText(R.string.m76);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((a) ((g2) n0.c(g2.class))).aa();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        g.f151584a.d(this.f87056f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        g.f151584a.c(this.f87056f);
    }
}
