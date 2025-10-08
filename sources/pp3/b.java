package pp3;

import android.view.MenuItem;
import com.tencent.mm.plugin.setting.ui.fixtools.FixSearchUI;

/* loaded from: classes7.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixSearchUI f329652d;

    public b(FixSearchUI fixSearchUI) {
        this.f329652d = fixSearchUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f329652d.finish();
        return true;
    }
}
