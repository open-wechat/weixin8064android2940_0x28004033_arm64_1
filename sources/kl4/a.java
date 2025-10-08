package kl4;

import android.view.MenuItem;
import com.tencent.mm.plugin.welab.ui.WelabAppInfoUI;

/* loaded from: classes8.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WelabAppInfoUI f291326d;

    public a(WelabAppInfoUI welabAppInfoUI) {
        this.f291326d = welabAppInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WelabAppInfoUI welabAppInfoUI = this.f291326d;
        welabAppInfoUI.hideVKB();
        welabAppInfoUI.finish();
        return true;
    }
}
