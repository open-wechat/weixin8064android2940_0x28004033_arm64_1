package rh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRegainUI;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PermissionRegainUI f345941d;

    public c(PermissionRegainUI permissionRegainUI) {
        this.f345941d = permissionRegainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f345941d.finish();
        return true;
    }
}
