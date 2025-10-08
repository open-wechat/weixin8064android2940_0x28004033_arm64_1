package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerPayDebugUI;

/* loaded from: classes.dex */
public final class n3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPayDebugUI f24899d;

    public n3(RepairerPayDebugUI repairerPayDebugUI) {
        this.f24899d = repairerPayDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24899d.finish();
        return true;
    }
}
