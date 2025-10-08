package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerFavDebugUI;

/* loaded from: classes.dex */
public final class f0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFavDebugUI f24809d;

    public f0(RepairerFavDebugUI repairerFavDebugUI) {
        this.f24809d = repairerFavDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24809d.finish();
        return true;
    }
}
