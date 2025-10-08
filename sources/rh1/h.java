package rh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionRequestUI f345951d;

    public h(PermissionRequestUI permissionRequestUI) {
        this.f345951d = permissionRequestUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f345951d.finish();
        return true;
    }
}
