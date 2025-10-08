package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerXLogUI;

/* loaded from: classes.dex */
public final class d6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXLogUI f24798d;

    public d6(RepairerXLogUI repairerXLogUI) {
        this.f24798d = repairerXLogUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24798d.finish();
        return false;
    }
}
