package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerSportUI;

/* loaded from: classes.dex */
public final class v4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSportUI f24987d;

    public v4(RepairerSportUI repairerSportUI) {
        this.f24987d = repairerSportUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24987d.finish();
        return false;
    }
}
