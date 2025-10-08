package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgDebugUI;

/* loaded from: classes.dex */
public final class q2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgDebugUI f24932d;

    public q2(RepairerMsgDebugUI repairerMsgDebugUI) {
        this.f24932d = repairerMsgDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24932d.finish();
        return true;
    }
}
