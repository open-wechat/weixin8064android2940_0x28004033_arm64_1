package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;

/* loaded from: classes7.dex */
public class h0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollectCreateQRCodeNewUI f263939d;

    public h0(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        this.f263939d = collectCreateQRCodeNewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CollectCreateQRCodeNewUI collectCreateQRCodeNewUI = this.f263939d;
        collectCreateQRCodeNewUI.setResult(0);
        collectCreateQRCodeNewUI.finish();
        return true;
    }
}
