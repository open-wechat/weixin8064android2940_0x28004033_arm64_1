package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ci implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VerifyPwdUI f69465d;

    public ci(VerifyPwdUI verifyPwdUI) {
        this.f69465d = verifyPwdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/VerifyPwdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VerifyPwdUI verifyPwdUI = this.f69465d;
        verifyPwdUI.hideVKB();
        oq4.l.h(verifyPwdUI, "setting", ".ui.setting.SettingsForgetPwdUI");
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/VerifyPwdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
