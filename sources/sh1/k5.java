package sh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartBackupIngUI;

/* loaded from: classes7.dex */
public final class k5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ StartBackupIngUI f356295d;

    public k5(StartBackupIngUI startBackupIngUI) {
        this.f356295d = startBackupIngUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f356295d.finish();
        return true;
    }
}
