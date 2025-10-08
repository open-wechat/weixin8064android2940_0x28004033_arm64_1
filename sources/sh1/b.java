package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class b implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ BackupRangeManagerUI f356166a;

    public b(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356166a = backupRangeManagerUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupRangeManagerUI", "onBackPressed, isOk=" + z16, null);
        BackupRangeManagerUI backupRangeManagerUI = this.f356166a;
        if (z16) {
            BackupRangeManagerUI.K6(backupRangeManagerUI);
        } else {
            Calendar calendar = BackupRangeManagerUI.f87366u;
            backupRangeManagerUI.N6();
        }
    }
}
