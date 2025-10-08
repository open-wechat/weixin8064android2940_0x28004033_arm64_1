package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerX2CDemoUI;

/* loaded from: classes.dex */
public final class r6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerX2CDemoUI f231472d;

    public r6(RepairerX2CDemoUI repairerX2CDemoUI) {
        this.f231472d = repairerX2CDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231472d.finish();
        return false;
    }
}
