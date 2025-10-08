package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class s0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24946d;

    public s0(RepairerFileListUI repairerFileListUI) {
        this.f24946d = repairerFileListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            RepairerFileListUI repairerFileListUI = this.f24946d;
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(repairerFileListUI);
            r1Var.g("\u662f\u5426\u786e\u8ba4\u6e05\u7a7a\u5f53\u524d\u76ee\u5f55\u6240\u6709\u6587\u4ef6\uff1f");
            r1Var.a(true);
            r1Var.b(new r0(repairerFileListUI));
            r1Var.o();
        }
    }
}
