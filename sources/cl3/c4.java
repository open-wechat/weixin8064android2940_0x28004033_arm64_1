package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerResetConfigUI;

/* loaded from: classes.dex */
public final class c4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResetConfigUI f24782d;

    public c4(RepairerResetConfigUI repairerResetConfigUI) {
        this.f24782d = repairerResetConfigUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24782d.finish();
        return false;
    }
}
