package pp3;

import android.view.MenuItem;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsFileListUI;

/* loaded from: classes.dex */
public final class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixToolsFileListUI f329659d;

    public i(FixToolsFileListUI fixToolsFileListUI) {
        this.f329659d = fixToolsFileListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f329659d.finish();
        return true;
    }
}
