package fh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLitePackageListUI;

/* loaded from: classes7.dex */
public final class h0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoamLitePackageListUI f229256d;

    public h0(RoamLitePackageListUI roamLitePackageListUI) {
        this.f229256d = roamLitePackageListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f229256d.finish();
        return true;
    }
}
