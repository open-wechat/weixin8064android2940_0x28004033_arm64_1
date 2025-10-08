package cg1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.backupmoveui.BackupUI;

/* loaded from: classes14.dex */
public class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupUI f23614d;

    public k1(BackupUI backupUI) {
        this.f23614d = backupUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f23614d.finish();
        return true;
    }
}
