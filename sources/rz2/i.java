package rz2;

import android.view.MenuItem;
import com.tencent.mm.plugin.label.ui.searchLabel.LabelSearchUI;

/* loaded from: classes10.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LabelSearchUI f351168d;

    public i(LabelSearchUI labelSearchUI) {
        this.f351168d = labelSearchUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f351168d.finish();
        return false;
    }
}
