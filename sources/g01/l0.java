package g01;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI;

/* loaded from: classes7.dex */
public class l0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountVerifyUI f234541d;

    public l0(SecurityAccountVerifyUI securityAccountVerifyUI) {
        this.f234541d = securityAccountVerifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String str = SecurityAccountVerifyUI.f68989t;
        SecurityAccountVerifyUI securityAccountVerifyUI = this.f234541d;
        securityAccountVerifyUI.K6();
        securityAccountVerifyUI.N6(1);
        return true;
    }
}
