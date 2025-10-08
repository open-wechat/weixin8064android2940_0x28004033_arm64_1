package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.s47;

/* loaded from: classes7.dex */
public class y4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f94184d;

    public y4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94184d = exdeviceProfileUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ExdeviceProfileUI exdeviceProfileUI = this.f94184d;
        if (itemId == 0) {
            m14.g.a(26);
            int i17 = exdeviceProfileUI.f93777y;
            String strValueOf = i17 != 0 ? String.valueOf(i17) : "--";
            s47 s47Var = exdeviceProfileUI.f93766n;
            new com.tencent.mm.plugin.exdevice.model.f3().b(exdeviceProfileUI, strValueOf, s47Var != null ? String.valueOf(s47Var.f409609e) : "__", exdeviceProfileUI.f93773u, new o4(exdeviceProfileUI));
            return;
        }
        if (itemId == 1) {
            m14.g.a(27);
            int i18 = ExdeviceProfileUI.N;
            com.tencent.mm.plugin.exdevice.model.f3 f3Var = new com.tencent.mm.plugin.exdevice.model.f3();
            int i19 = exdeviceProfileUI.f93777y;
            String strValueOf2 = i19 != 0 ? String.valueOf(i19) : "--";
            s47 s47Var2 = exdeviceProfileUI.f93766n;
            f3Var.b(exdeviceProfileUI, strValueOf2, s47Var2 != null ? String.valueOf(s47Var2.f409609e) : "0", exdeviceProfileUI.f93773u, new n4(exdeviceProfileUI));
            return;
        }
        if (itemId == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceProfileUI", "ap: start to del: %s", exdeviceProfileUI.f93761f);
            rg0.j1.n().f345592b.g(new tv1.i(exdeviceProfileUI.f93761f, exdeviceProfileUI.H));
            return;
        }
        if (itemId == 3) {
            tw4.e1.G(exdeviceProfileUI.getContext(), exdeviceProfileUI.getString(R.string.c5l), null, true, new x4(this), null);
            return;
        }
        if (itemId != 4) {
            if (itemId != 5) {
                return;
            }
            m14.g.a(41);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", exdeviceProfileUI.C);
            oq4.l.j(exdeviceProfileUI, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        exdeviceProfileUI.B = true;
        m14.g.a(10);
        uv1.c cVarKa = com.tencent.mm.plugin.exdevice.model.l3.Ka();
        String str = exdeviceProfileUI.f93763h;
        String str2 = exdeviceProfileUI.f93761f;
        cVarKa.getClass();
        rg0.j1.n().f345592b.g(new tv1.o(str2, str, 3, ""));
    }
}
