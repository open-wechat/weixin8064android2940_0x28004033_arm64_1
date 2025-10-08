package hl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.RepairerRefreshLayoutDemoUI;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerRefreshLayoutDemoUI f263203d;

    public b(RepairerRefreshLayoutDemoUI repairerRefreshLayoutDemoUI) {
        this.f263203d = repairerRefreshLayoutDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f263203d.finish();
        return true;
    }
}
