package as2;

import android.view.MenuItem;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUIOld;

/* loaded from: classes7.dex */
public final class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyAcceptUIOld f8950d;

    public k(ForceNotifyAcceptUIOld forceNotifyAcceptUIOld) {
        this.f8950d = forceNotifyAcceptUIOld;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f8950d.onBackPressed();
        return true;
    }
}
