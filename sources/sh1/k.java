package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupRangeManagerUI f356278d;

    public k(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356278d = backupRangeManagerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Calendar calendar = BackupRangeManagerUI.f87366u;
        this.f356278d.O6();
    }
}
