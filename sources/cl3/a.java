package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.BaseRepairerPrefUI;

/* loaded from: classes.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseRepairerPrefUI f24744d;

    public a(BaseRepairerPrefUI baseRepairerPrefUI) {
        this.f24744d = baseRepairerPrefUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24744d.onBackPressed();
        return true;
    }
}
