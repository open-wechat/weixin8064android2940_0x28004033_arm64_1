package sh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageDeleteConfirmUI;

/* loaded from: classes7.dex */
public final class e2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PackageDeleteConfirmUI f356206d;

    public e2(PackageDeleteConfirmUI packageDeleteConfirmUI) {
        this.f356206d = packageDeleteConfirmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f356206d.onBackPressed();
        return true;
    }
}
