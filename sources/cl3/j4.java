package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerSearchUI;

/* loaded from: classes.dex */
public final class j4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSearchUI f24859d;

    public j4(RepairerSearchUI repairerSearchUI) {
        this.f24859d = repairerSearchUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24859d.finish();
        return true;
    }
}
