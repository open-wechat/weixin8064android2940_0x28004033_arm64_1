package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes10.dex */
public class z1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264147d;

    public z1(CollectMainUI collectMainUI) {
        this.f264147d = collectMainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f264147d.finish();
        return true;
    }
}
