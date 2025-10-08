package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerFolderUI;

/* loaded from: classes.dex */
public final class b1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFolderUI f24761d;

    public b1(RepairerFolderUI repairerFolderUI) {
        this.f24761d = repairerFolderUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24761d.finish();
        return false;
    }
}
