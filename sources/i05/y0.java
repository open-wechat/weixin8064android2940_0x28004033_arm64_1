package i05;

import android.view.MenuItem;
import com.tencent.mm.ui.contact.privacy.TopStorySettingVisibilityDetailUI;

/* loaded from: classes7.dex */
public class y0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f266070d;

    public y0(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI) {
        this.f266070d = topStorySettingVisibilityDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f266070d.finish();
        return true;
    }
}
