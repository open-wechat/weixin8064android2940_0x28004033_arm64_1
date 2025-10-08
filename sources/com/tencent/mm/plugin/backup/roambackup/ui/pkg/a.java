package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartBackupIngUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import jh1.i1;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StartBackupIngUI.BackupTaskStatusView f87468d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f87469e;

    public a(StartBackupIngUI.BackupTaskStatusView backupTaskStatusView, com.tencent.wechat.aff.affroam.g gVar) {
        this.f87468d = backupTaskStatusView;
        this.f87469e = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/StartBackupIngUI$BackupTaskStatusView$onStopClicked$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StartBackupIngUI.BackupTaskStatusView backupTaskStatusView = this.f87468d;
        String str = backupTaskStatusView.f87461v;
        StringBuilder sb6 = new StringBuilder("stop backup task by pkgId=");
        com.tencent.wechat.aff.affroam.g gVar = this.f87469e;
        sb6.append(gVar.f202440d);
        m2.j(str, sb6.toString(), null);
        i1.f279987a.i(gVar.f202440d);
        MMActivity mMActivity = backupTaskStatusView.f87462w;
        if (mMActivity == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        mMActivity.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/StartBackupIngUI$BackupTaskStatusView$onStopClicked$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
