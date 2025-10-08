package jg1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.backupui.BackupChooseModeUI;

/* loaded from: classes7.dex */
public final class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupChooseModeUI f279804d;

    public j(BackupChooseModeUI backupChooseModeUI) {
        this.f279804d = backupChooseModeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f279804d.finish();
        return true;
    }
}
