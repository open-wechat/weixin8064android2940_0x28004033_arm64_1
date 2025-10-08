package oo3;

import android.view.MenuItem;
import com.tencent.mm.plugin.search.ui.FTSInfoUI;

/* loaded from: classes9.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSInfoUI f321233d;

    public a(FTSInfoUI fTSInfoUI) {
        this.f321233d = fTSInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f321233d.finish();
        return false;
    }
}
