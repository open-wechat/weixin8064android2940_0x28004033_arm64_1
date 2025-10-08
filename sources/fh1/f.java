package fh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.roamlite.CreateRoamLitePkgUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CreateRoamLitePkgUI f229250d;

    public f(CreateRoamLitePkgUI createRoamLitePkgUI) {
        this.f229250d = createRoamLitePkgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        WeakReference weakReference = CreateRoamLitePkgUI.f87270t;
        this.f229250d.L6();
        return true;
    }
}
