package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPickerDemoUI;

/* loaded from: classes.dex */
public final class w4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPickerDemoUI f231509d;

    public w4(RepairerPickerDemoUI repairerPickerDemoUI) {
        this.f231509d = repairerPickerDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231509d.finish();
        return true;
    }
}
