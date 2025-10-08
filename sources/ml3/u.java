package ml3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.monitor.RepairerMonitorUI;

/* loaded from: classes6.dex */
public final class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMonitorUI f305810d;

    public u(RepairerMonitorUI repairerMonitorUI) {
        this.f305810d = repairerMonitorUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        RepairerMonitorUI repairerMonitorUI = this.f305810d;
        if (repairerMonitorUI.L6().p2(2)) {
            return true;
        }
        repairerMonitorUI.finish();
        return true;
    }
}
