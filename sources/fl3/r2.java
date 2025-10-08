package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerKeyboardChangeDemoUI;

/* loaded from: classes.dex */
public final class r2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerKeyboardChangeDemoUI f231469d;

    public r2(RepairerKeyboardChangeDemoUI repairerKeyboardChangeDemoUI) {
        this.f231469d = repairerKeyboardChangeDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231469d.finish();
        return true;
    }
}
