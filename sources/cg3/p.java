package cg3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;

/* loaded from: classes7.dex */
public class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizInfoSettingUI f23694d;

    public p(NewBizInfoSettingUI newBizInfoSettingUI) {
        this.f23694d = newBizInfoSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f23694d.finish();
        return true;
    }
}
