package qp3;

import android.view.MenuItem;
import com.tencent.mm.plugin.setting.ui.qrcode.ShowQRCodeStep1UI;

/* loaded from: classes6.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShowQRCodeStep1UI f338790d;

    public m(ShowQRCodeStep1UI showQRCodeStep1UI) {
        this.f338790d = showQRCodeStep1UI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShowQRCodeStep1UI showQRCodeStep1UI = this.f338790d;
        showQRCodeStep1UI.hideVKB();
        showQRCodeStep1UI.finish();
        return true;
    }
}
