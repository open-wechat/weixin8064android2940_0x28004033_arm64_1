package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindMobileVerifyUI;

/* loaded from: classes7.dex */
public class u2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMobileVerifyUI f341141d;

    public u2(BindMobileVerifyUI bindMobileVerifyUI) {
        this.f341141d = bindMobileVerifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f341141d.finish();
        return true;
    }
}
