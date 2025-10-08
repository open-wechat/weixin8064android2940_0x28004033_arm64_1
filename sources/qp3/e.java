package qp3;

import android.view.MenuItem;
import com.tencent.mm.plugin.setting.ui.qrcode.ShareMicroMsgChoiceUI;

/* loaded from: classes.dex */
public class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareMicroMsgChoiceUI f338783d;

    public e(ShareMicroMsgChoiceUI shareMicroMsgChoiceUI) {
        this.f338783d = shareMicroMsgChoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShareMicroMsgChoiceUI shareMicroMsgChoiceUI = this.f338783d;
        shareMicroMsgChoiceUI.hideVKB();
        shareMicroMsgChoiceUI.finish();
        return true;
    }
}
