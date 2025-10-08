package com.tencent.mm.plugin.aa.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GroupPayPfClickReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.math.RoundingMode;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class x2 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public String f68657d;

    /* renamed from: e, reason: collision with root package name */
    public final WalletFormView f68658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68659f;

    public x2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI, String str, WalletFormView walletFormView) {
        this.f68659f = launchAAByPersonAmountSelectUI;
        this.f68657d = str;
        this.f68658e = walletFormView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        try {
            String string = editable.toString();
            if (string.startsWith("0") && string.charAt(1) != '0' && string.charAt(1) != '.') {
                editable.delete(0, 1);
            }
            if (string.startsWith(".")) {
                editable.insert(0, "0");
            }
            if (string.startsWith("0") && string.charAt(1) == '0') {
                editable.delete(1, string.length());
            }
            String string2 = editable.toString();
            int iIndexOf = string2.indexOf(".");
            int length = string2.length();
            if (iIndexOf >= 0 && length - iIndexOf > 2) {
                editable.delete(iIndexOf + 3, length);
            }
            int iLastIndexOf = string2.lastIndexOf(".");
            if (iLastIndexOf != iIndexOf && iLastIndexOf > 0 && length > iLastIndexOf) {
                editable.delete(iLastIndexOf, length);
            }
        } catch (Exception unused) {
        }
        boolean zJ0 = x8.J0(editable);
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = this.f68659f;
        if (zJ0 || x8.F(editable.toString(), 0.0d) <= 0.0d) {
            ((HashMap) launchAAByPersonAmountSelectUI.f68307r).remove(this.f68657d);
        } else {
            ((HashMap) launchAAByPersonAmountSelectUI.f68307r).put(this.f68657d, editable.toString());
        }
        WalletFormView walletFormView = this.f68658e;
        if (walletFormView == null || com.tencent.mm.wallet_core.ui.r1.j0(walletFormView.getText(), "100", 2, RoundingMode.HALF_UP).doubleValue() <= launchAAByPersonAmountSelectUI.f68311v) {
            walletFormView.setContentTextColorRes(R.color.a0c);
        } else {
            walletFormView.setContentTextColorRes(R.color.f35373ac);
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = launchAAByPersonAmountSelectUI.f68314y;
        Runnable runnable = launchAAByPersonAmountSelectUI.C;
        q3Var.removeCallbacks(runnable);
        launchAAByPersonAmountSelectUI.f68314y.postDelayed(runnable, 50L);
        if (launchAAByPersonAmountSelectUI.f68315z == 6) {
            GroupPayPfClickReportStruct groupPayPfClickReportStruct = new GroupPayPfClickReportStruct();
            groupPayPfClickReportStruct.f55559d = 3;
            groupPayPfClickReportStruct.k();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
