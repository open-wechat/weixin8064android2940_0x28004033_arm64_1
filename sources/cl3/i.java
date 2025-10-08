package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.CDNDebugIPConfigUI;

/* loaded from: classes.dex */
public final class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CDNDebugIPConfigUI f24842d;

    public i(CDNDebugIPConfigUI cDNDebugIPConfigUI) {
        this.f24842d = cDNDebugIPConfigUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24842d.finish();
        return false;
    }
}
