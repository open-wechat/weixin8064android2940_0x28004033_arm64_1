package pp3;

import android.view.MenuItem;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;

/* loaded from: classes6.dex */
public class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixToolsUplogUI f329701d;

    public y(FixToolsUplogUI fixToolsUplogUI) {
        this.f329701d = fixToolsUplogUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f329701d.finish();
        return true;
    }
}
