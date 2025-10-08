package dg3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoAuthMainUI;

/* loaded from: classes3.dex */
public final class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewBizInfoAuthMainUI f211179d;

    public l(NewBizInfoAuthMainUI newBizInfoAuthMainUI) {
        this.f211179d = newBizInfoAuthMainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f211179d.finish();
        return true;
    }
}
