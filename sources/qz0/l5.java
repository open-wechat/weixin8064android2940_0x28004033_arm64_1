package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.VerifyQQUI;

/* loaded from: classes13.dex */
public class l5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VerifyQQUI f341068d;

    public l5(VerifyQQUI verifyQQUI) {
        this.f341068d = verifyQQUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        VerifyQQUI verifyQQUI = this.f341068d;
        verifyQQUI.hideVKB();
        int i16 = VerifyQQUI.f68865r;
        verifyQQUI.N6(1);
        return true;
    }
}
