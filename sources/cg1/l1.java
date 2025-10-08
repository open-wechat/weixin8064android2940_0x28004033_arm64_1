package cg1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupUI;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class l1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupUI f23616d;

    public l1(BackupUI backupUI) {
        this.f23616d = backupUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        BackupUI backupUI = this.f23616d;
        if (x8.K0(zf1.l.A(backupUI))) {
            if (BackupUI.f87033i) {
                backupUI.f87035g.setText(R.string.acc);
                backupUI.f87035g.setTextColor(backupUI.getResources().getColor(R.color.f35538ek));
                backupUI.f87034f.setEnabled(false);
                BackupUI.f87033i = false;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11788, 2);
            }
        } else if (!BackupUI.f87033i) {
            backupUI.f87035g.setText(R.string.acd);
            backupUI.f87035g.setTextColor(backupUI.getResources().getColor(R.color.f35539el));
            backupUI.f87034f.setEnabled(true);
            BackupUI.f87033i = true;
        }
        return true;
    }
}
