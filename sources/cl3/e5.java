package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerUDRUI;

/* loaded from: classes.dex */
public final class e5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUDRUI f24806d;

    public e5(RepairerUDRUI repairerUDRUI) {
        this.f24806d = repairerUDRUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24806d.finish();
        return false;
    }
}
