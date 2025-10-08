package bh3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;

/* loaded from: classes6.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16131d;

    public v(ComposeUI composeUI) {
        this.f16131d = composeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ComposeUI composeUI = this.f16131d;
        if ((ComposeUI.K6(composeUI, false) && composeUI.N == 20) || composeUI.N == 21) {
            tw4.e1.z(composeUI.getContext(), composeUI.getString(R.string.f48525hk4), "", composeUI.getString(R.string.hk6), composeUI.getString(R.string.f46319sg), new u(this), null);
            return true;
        }
        composeUI.setResult(0);
        composeUI.finish();
        return true;
    }
}
