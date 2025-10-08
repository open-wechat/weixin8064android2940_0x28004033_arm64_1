package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerResDownloadUI;

/* loaded from: classes.dex */
public final class w3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResDownloadUI f24995d;

    public w3(RepairerResDownloadUI repairerResDownloadUI) {
        this.f24995d = repairerResDownloadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24995d.finish();
        return false;
    }
}
