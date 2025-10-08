package ml3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.monitor.RepairerMonitorUI;

/* loaded from: classes6.dex */
public final class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMonitorUI f305811d;

    public x(RepairerMonitorUI repairerMonitorUI) {
        this.f305811d = repairerMonitorUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f305811d.L6().H1(true, 2);
        return true;
    }
}
