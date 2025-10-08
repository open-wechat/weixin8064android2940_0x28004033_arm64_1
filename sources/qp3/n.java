package qp3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.qrcode.ShowQRCodeStep1UI;
import tw4.e1;

/* loaded from: classes6.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShowQRCodeStep1UI f338791d;

    public n(ShowQRCodeStep1UI showQRCodeStep1UI) {
        this.f338791d = showQRCodeStep1UI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShowQRCodeStep1UI showQRCodeStep1UI = this.f338791d;
        e1.h(showQRCodeStep1UI, "", new String[]{showQRCodeStep1UI.getString(R.string.ih2), showQRCodeStep1UI.getString(R.string.ih5)}, "", false, new p(showQRCodeStep1UI));
        return true;
    }
}
