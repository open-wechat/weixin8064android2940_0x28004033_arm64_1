package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class z0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f25024d;

    public z0(RepairerFileListUI repairerFileListUI) {
        this.f25024d = repairerFileListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        RepairerFileListUI repairerFileListUI = this.f25024d;
        switch (itemId) {
            case 1:
                RepairerFileListUI.L6(repairerFileListUI, t0.f24961d);
                break;
            case 2:
                RepairerFileListUI.L6(repairerFileListUI, u0.f24974d);
                break;
            case 3:
                RepairerFileListUI.L6(repairerFileListUI, v0.f24982d);
                break;
            case 4:
                RepairerFileListUI.L6(repairerFileListUI, w0.f24990d);
                break;
            case 5:
                RepairerFileListUI.L6(repairerFileListUI, x0.f25002d);
                break;
            case 6:
                RepairerFileListUI.L6(repairerFileListUI, y0.f25013d);
                break;
        }
    }
}
