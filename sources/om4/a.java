package om4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wxgamecard.ui.WxGamePushSettingUI;

/* loaded from: classes4.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxGamePushSettingUI f321043d;

    public a(WxGamePushSettingUI wxGamePushSettingUI) {
        this.f321043d = wxGamePushSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f321043d.finish();
        return true;
    }
}
