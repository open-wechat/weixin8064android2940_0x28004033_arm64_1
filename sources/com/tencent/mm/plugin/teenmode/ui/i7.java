package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TeenModeVerifyPwdUI f163130d;

    public i7(TeenModeVerifyPwdUI teenModeVerifyPwdUI) {
        this.f163130d = teenModeVerifyPwdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/TeenModeVerifyPwdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TeenModeVerifyPwdUI teenModeVerifyPwdUI = this.f163130d;
        teenModeVerifyPwdUI.hideVKB();
        oq4.l.h(teenModeVerifyPwdUI, "setting", ".ui.setting.SettingsForgetPwdUI");
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/TeenModeVerifyPwdUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
