package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public class p3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelfQRCodeUI f151894d;

    public p3(SelfQRCodeUI selfQRCodeUI) {
        this.f151894d = selfQRCodeUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        SelfQRCodeUI selfQRCodeUI = this.f151894d;
        if (itemId == 1) {
            String str = SelfQRCodeUI.D;
            selfQRCodeUI.getClass();
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(selfQRCodeUI, new e4(selfQRCodeUI), new m3(selfQRCodeUI));
            return;
        }
        if (itemId == 2) {
            String str2 = SelfQRCodeUI.D;
            selfQRCodeUI.M6(0);
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            SelfQRCodeUI.L6(selfQRCodeUI);
        } else {
            if (gp.b.g(selfQRCodeUI.getContext()) || gp.b.x(selfQRCodeUI.getContext()) || gp.b.c(selfQRCodeUI.getContext(), true)) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("key_scan_report_enter_scene", 4);
            oq4.l.j(selfQRCodeUI.getContext(), "scanner", ".ui.BaseScanUI", intent, null);
        }
    }
}
