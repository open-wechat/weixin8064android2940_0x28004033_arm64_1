package pp3;

import android.view.MenuItem;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUpLogUploadingUI;

/* loaded from: classes10.dex */
public class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FixToolsUpLogUploadingUI f329674d;

    public r(FixToolsUpLogUploadingUI fixToolsUpLogUploadingUI) {
        this.f329674d = fixToolsUpLogUploadingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = FixToolsUpLogUploadingUI.f150698r;
        this.f329674d.N6(1);
        return true;
    }
}
