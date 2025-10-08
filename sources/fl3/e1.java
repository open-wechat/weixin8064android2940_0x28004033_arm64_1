package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerFlutterEmojiBridgeUI;

/* loaded from: classes.dex */
public final class e1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFlutterEmojiBridgeUI f231344d;

    public e1(RepairerFlutterEmojiBridgeUI repairerFlutterEmojiBridgeUI) {
        this.f231344d = repairerFlutterEmojiBridgeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231344d.finish();
        return true;
    }
}
