package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24855d;

    public j0(RepairerFileListUI repairerFileListUI) {
        this.f24855d = repairerFileListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24855d.finish();
        return true;
    }
}
