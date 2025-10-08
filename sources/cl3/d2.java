package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerMagicBootsUI;

/* loaded from: classes.dex */
public final class d2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMagicBootsUI f24792d;

    public d2(RepairerMagicBootsUI repairerMagicBootsUI) {
        this.f24792d = repairerMagicBootsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24792d.finish();
        return false;
    }
}
