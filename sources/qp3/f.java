package qp3;

import android.view.MenuItem;
import com.tencent.mm.plugin.setting.ui.qrcode.ShareToQQUI;

/* loaded from: classes.dex */
public class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareToQQUI f338784d;

    public f(ShareToQQUI shareToQQUI) {
        this.f338784d = shareToQQUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShareToQQUI shareToQQUI = this.f338784d;
        shareToQQUI.hideVKB();
        shareToQQUI.finish();
        return true;
    }
}
