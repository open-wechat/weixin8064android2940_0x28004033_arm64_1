package com.tencent.mm.plugin.aa.ui;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.List;

/* loaded from: classes7.dex */
public class x3 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68660d;

    public x3(LaunchAAUI launchAAUI) {
        this.f68660d = launchAAUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        LaunchAAUI launchAAUI = this.f68660d;
        if (iIndexOf >= 0 && length - iIndexOf > 3) {
            WalletFormView.g(launchAAUI.D.getContentEt(), string, iIndexOf + 3, length);
        } else if (iIndexOf > 6) {
            WalletFormView.g(launchAAUI.D.getContentEt(), string, 6, iIndexOf);
        } else if (iIndexOf == -1 && length > 6) {
            WalletFormView.g(launchAAUI.D.getContentEt(), string, 6, length);
        }
        double dF = x8.F(editable.toString(), 0.0d);
        List list = launchAAUI.H;
        if (list == null || list.size() <= 0 || (dF * 100.0d) / launchAAUI.H.size() <= launchAAUI.W.b()) {
            launchAAUI.f68327p = false;
        } else {
            launchAAUI.f68327p = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 2);
        }
        if (gg5.b.a(launchAAUI.getContext()).b()) {
            if (string.length() == 0) {
                launchAAUI.D.getContentEt().setHint(launchAAUI.getString(R.string.g_r));
            } else {
                launchAAUI.D.getContentEt().setHint((CharSequence) null);
            }
        }
        launchAAUI.D.post(new w3(this));
        launchAAUI.z7();
        launchAAUI.y7();
        launchAAUI.x7();
        launchAAUI.W6(3);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
