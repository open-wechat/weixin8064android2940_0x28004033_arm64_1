package kl4;

import android.view.MenuItem;
import com.tencent.mm.plugin.welab.ui.WelabMainUI;

/* loaded from: classes.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WelabMainUI f291335d;

    public i(WelabMainUI welabMainUI) {
        this.f291335d = welabMainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WelabMainUI welabMainUI = this.f291335d;
        welabMainUI.hideVKB();
        welabMainUI.finish();
        return true;
    }
}
