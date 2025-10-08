package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerMMKVSetUI;

/* loaded from: classes.dex */
public final class z1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMMKVSetUI f25025d;

    public z1(RepairerMMKVSetUI repairerMMKVSetUI) {
        this.f25025d = repairerMMKVSetUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f25025d.finish();
        return false;
    }
}
