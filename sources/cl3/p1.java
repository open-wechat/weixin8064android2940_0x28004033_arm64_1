package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerLoginAndRegUI;

/* loaded from: classes.dex */
public final class p1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerLoginAndRegUI f24918d;

    public p1(RepairerLoginAndRegUI repairerLoginAndRegUI) {
        this.f24918d = repairerLoginAndRegUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24918d.finish();
        return true;
    }
}
