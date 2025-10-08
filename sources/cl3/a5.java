package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerTestConfigUI;

/* loaded from: classes.dex */
public final class a5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerTestConfigUI f24751d;

    public a5(RepairerTestConfigUI repairerTestConfigUI) {
        this.f24751d = repairerTestConfigUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24751d.finish();
        return false;
    }
}
