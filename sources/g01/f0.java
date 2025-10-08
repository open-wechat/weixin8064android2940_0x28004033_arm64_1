package g01;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountIntroUI;

/* loaded from: classes7.dex */
public class f0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountIntroUI f234529d;

    public f0(SecurityAccountIntroUI securityAccountIntroUI) {
        this.f234529d = securityAccountIntroUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String str = SecurityAccountIntroUI.f68980q;
        SecurityAccountIntroUI securityAccountIntroUI = this.f234529d;
        l01.a.e(securityAccountIntroUI.f68988p);
        securityAccountIntroUI.K6();
        securityAccountIntroUI.N6(1);
        return true;
    }
}
