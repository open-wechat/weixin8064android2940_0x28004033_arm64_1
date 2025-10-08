package as2;

import android.view.MenuItem;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;

/* loaded from: classes3.dex */
public final class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ForceNotifyListUI f9006d;

    public y(ForceNotifyListUI forceNotifyListUI) {
        this.f9006d = forceNotifyListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f9006d.onBackPressed();
        return true;
    }
}
