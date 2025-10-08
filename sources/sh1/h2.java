package sh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageDeleteConfirmUI;

/* loaded from: classes7.dex */
public final class h2 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ PackageDeleteConfirmUI f356248d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f356249e;

    public h2(PackageDeleteConfirmUI packageDeleteConfirmUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f356248d = packageDeleteConfirmUI;
        this.f356249e = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("PackageDeleteConfirmUI", "on menu item clicked, idx=" + i16, null);
        if (i16 == 0) {
            PackageDeleteConfirmUI.L6(this.f356248d);
        }
        this.f356249e.t();
    }
}
