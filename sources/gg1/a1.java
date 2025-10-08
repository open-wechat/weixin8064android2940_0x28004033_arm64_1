package gg1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import tw4.t4;

/* loaded from: classes13.dex */
public class a1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ b1 f246814d;

    public a1(b1 b1Var) {
        this.f246814d = b1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 0) {
            return;
        }
        BackupPcUI backupPcUI = this.f246814d.f246819d.f246846d;
        boolean z16 = BackupPcUI.f87047p;
        backupPcUI.S6();
    }
}
