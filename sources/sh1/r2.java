package sh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;

/* loaded from: classes7.dex */
public final class r2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PackageManagerUI f356375d;

    public r2(PackageManagerUI packageManagerUI) {
        this.f356375d = packageManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f356375d.onBackPressed();
        return true;
    }
}
