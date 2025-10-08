package pi2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;

/* loaded from: classes3.dex */
public final class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327492d;

    public m(FinderLiveOrderUI finderLiveOrderUI) {
        this.f327492d = finderLiveOrderUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f327492d.finish();
        return true;
    }
}
