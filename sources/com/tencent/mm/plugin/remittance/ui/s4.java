package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class s4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148637d;

    public s4(RemittanceDetailUI remittanceDetailUI) {
        this.f148637d = remittanceDetailUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        RemittanceDetailUI remittanceDetailUI = this.f148637d;
        int i17 = remittanceDetailUI.f148037f2;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == R.id.lv7) {
            string = remittanceDetailUI.f148063w.getText().toString().trim();
        } else {
            if (i17 == R.id.lua) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(remittanceDetailUI.f148065x.getText().toString().trim() + " ");
                String strTrim = remittanceDetailUI.f148071z.getText().toString().trim();
                if (strTrim.endsWith(remittanceDetailUI.getString(R.string.hz9))) {
                    sb6.append(strTrim.substring(0, strTrim.length() - 4));
                } else {
                    sb6.append(strTrim);
                }
                string = sb6.toString();
            } else {
                if (i17 == R.id.lv6) {
                    string = remittanceDetailUI.T.getText().toString().trim();
                } else {
                    if (i17 == R.id.lub) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(remittanceDetailUI.U.getText().toString().trim() + " ");
                        String strTrim2 = remittanceDetailUI.W.getText().toString().trim();
                        if (strTrim2.endsWith(remittanceDetailUI.getString(R.string.hz9))) {
                            sb7.append(strTrim2.substring(0, strTrim2.length() - 4));
                        } else {
                            sb7.append(strTrim2);
                        }
                        string = sb7.toString();
                    } else {
                        string = "";
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, null, string, null);
        tw4.e1.S(remittanceDetailUI, remittanceDetailUI.getString(R.string.f46332st));
    }
}
