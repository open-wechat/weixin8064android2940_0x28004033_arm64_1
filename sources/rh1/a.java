package rh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionDeniedUI;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PermissionDeniedUI f345939d;

    public a(PermissionDeniedUI permissionDeniedUI) {
        this.f345939d = permissionDeniedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f345939d.finish();
        return true;
    }
}
